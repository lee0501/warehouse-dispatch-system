import Button from '@mui/material/Button'
import Container from '@mui/material/Container' //限制內容寬度
import Stack from '@mui/material/Stack' //排列子元件
import TextField from '@mui/material/TextField' //輸入框框
import Typography from '@mui/material/Typography' //文字元件
import Alert from '@mui/material/Alert'
import Box from '@mui/material/Box' // 提供版面容器
import Paper from '@mui/material/Paper' // 提供白色卡片區域
import CircularProgress from '@mui/material/CircularProgress'

import './App.css'
import { useState } from 'react'

function App() {
  //const[目前的值（參數）, 修改這個參數被定義過的方法] = useState(初始值)
  const [employeeId, setEmployeeId] = useState('') //save the employeeId from input field, default value is empty string（空字串）
  const [employeeName, setEmployeeName] = useState('') //save the employeeName from input field, default value is empty string （空字串）

  const [employee, setEmployee] = useState(null) //save the employee data from backend（有成功查詢到的員工資料，非輸入的值，預設為空值，是存後端成功的回傳）
  const [searchError, setSearchError] = useState('') //save the error message from backend（有查詢失敗的訊息，非輸入的值，預設為空字串，是存後端失敗的回傳）
  const [loading, setLoading] = useState(false) //save the loading status, default value is false（查詢狀態，預設為false，表示沒有查詢中）

  async function handleSearch(event) { //handle the search button click event
    event.preventDefault() //prevent the default form submission behavior, so the page won't reload when the form is submitted（防止表單提交的預設行為，避免頁面重新載入）

    //trim() method removes whitespace from both ends of a string（去除字串前後的空白）
    //target is to nomalize the user input
    const normalizedEmployeeId = employeeId.trim()
    const normalizedEmployeeName = employeeName.trim()

    if (
      normalizedEmployeeId === '' && //id is empty
      normalizedEmployeeName === '' // name is empty
    ) {
      setEmployee(null)
      setSearchError('請至少輸入員工編號或員工姓名') // can't be null in both fields at the sane time
      return
    }

    const params = new URLSearchParams() //URLSearchParams is a built-in JavaScript class that provides methods to work with the query string of a URL（內建的JavaScript類別，提供操作URL查詢字串的方法）
    //建立一個空的 query parameter 工具

    if (normalizedEmployeeId !== '') {
      params.set('employeeId', normalizedEmployeeId)
      //have value, so set the query parameter 'employeeId' to the normalizedEmployeeId, ootherwise, if the normalizedEmployeeId is empty, it won't be added to the query parameter
    }

    if (normalizedEmployeeName !== '') {
      params.set('employeeName', normalizedEmployeeName)
    }

    //set the loading status to true, means the search is in progress（開始查詢前）
    setLoading(true) // start of search, set loading status to true
    setEmployee(null) //clear the previous employee data, so the previous employee data won't be displayed when the new search is in progress
    setSearchError('') //clear the previous search error message

    try { //try to fetch the employee data from backend, if the fetch fails, it will throw an error and go to the catch block
      //http request to backend server
      const response = await fetch( //fetch default is GET method
        //await means wait for the fetch to complete before continuing to the next line of code(暫停這個函式的後續處理，等待 HTTP response 回來)
        `/api/employees/search?${params.toString()}`,
      )

      const responseData = await response.json() //turn the response to json format, so we can use it in the frontend (json data into JavaScript object)

      //check if the response is ok, if not, set the search error message to the message from backend, otherwise, set the employee data to the response data
      if (!response.ok) {
        setSearchError(
          responseData.message || '員工查詢失敗',
        )
        return
      }

      setEmployee(responseData) //save and return the employee data from backend
      // match line 19  'const [employee, setEmployee] = useState(null)' 有成功查到跟回傳後就執行setEmployee(responseData)
    } catch { //really catch the error, if the fetch fails, it will go to this block, and set the search error message to '目前無法連線至員工查詢服務'
      //404, 400, 500, 503, etc. are not considered as errors, they are considered as successful responses with error status codes, so they won't go to the catch block, they will go to the if (!response.ok) block
      //here means the fetch failed, maybe the backend server is down, or the network is down(處理的事例如：後端完全沒啟動、無法建立網路連線、proxy無法傳送、response.json()解析失敗)
      setSearchError('目前無法連線至員工查詢服務')
    } finally {
      setLoading(false) //end of search
    }
  }

  return ( // JSX code for the component(回傳的畫面 要包含的資訊這邊都要有)
    <Container
      maxWidth="lg"
      className="package-page"
      sx={{ py: 6, textAlign: 'left' }}
    >
      <Stack spacing={3} sx={{ paddingTop: 6 }}>
        <Typography variant="h4">
          包裹登記系統
        </Typography>

        <Box
          sx={{
            display: 'grid',
            gridTemplateColumns: {
              xs: '1fr',
              md: '1fr 1fr',
            },
            gap: 3,
            alignItems: 'start',
          }}
        >
          <Paper sx={{ p: 3 }}>
            <Box
              component="form"
              onSubmit={handleSearch}
            >
              <Stack spacing={2}>
                <Typography variant="h6">
                  員工查詢
                </Typography>

                <TextField
                  label="員工編號"
                  placeholder="例如：E12345" //placeholder 預設給人理解怎麼填的範例
                  fullWidth
                  value={employeeId}
                  disabled={loading}
                  onChange={(event) =>
                    setEmployeeId(event.target.value)
                  }
                />

                <TextField
                  label="員工姓名"
                  placeholder="例如：陳小美或 Amy Chen"
                  fullWidth
                  value={employeeName}
                  disabled={loading}
                  onChange={(event) =>
                    setEmployeeName(event.target.value)
                  }
                />

                <Button
                  type="submit"
                  variant="contained"
                  size="large"
                  disabled={loading}
                  sx={{ alignSelf: 'center' }}
                >
                  {loading ? '查詢中……' : '查詢員工'}
                </Button>
              </Stack>
            </Box>
          </Paper>

          <Paper sx={{ p: 3, minHeight: 220 }}>
            <Stack spacing={2}>
              <Typography variant="h6">
                員工資訊
              </Typography>

              {loading && (
                <Stack
                  direction="row"
                  spacing={2}
                  alignItems="center"
                >
                  <CircularProgress size={24} />

                  <Typography>
                    正在查詢員工資料……
                  </Typography>
                </Stack>
              )}

              {!loading && searchError && ( //如果不是loading狀態，且有searchError訊息，就顯示Alert means:can't find the employee data, so show the error message from backend
                <Alert severity="error">
                  {searchError}
                </Alert>
              )}

              {!loading && !searchError && employee && (
                <Stack spacing={1}>
                  <Typography>
                    員工編號：{employee.employeeId}
                  </Typography>

                  <Typography>
                    英文姓名：{employee.employeeEngName}
                  </Typography>

                  <Typography>
                    中文姓名：{employee.employeeChName}
                  </Typography>

                  <Typography>
                    所屬部門：{employee.department}
                  </Typography>
                </Stack>
              )}

              {!loading && !searchError && !employee && (
                <Typography color="text.secondary">
                  請輸入員工編號或姓名進行查詢。
                </Typography>
              )}
            </Stack>
          </Paper>
        </Box>
      </Stack>
    </Container>
  )//呈現畫面的內容結束
}

export default App