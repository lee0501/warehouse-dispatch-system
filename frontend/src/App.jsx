import Button from '@mui/material/Button'
import Container from '@mui/material/Container' //限制內容寬度
import Stack from '@mui/material/Stack' //排列子元件
import TextField from '@mui/material/TextField' //輸入框框
import Typography from '@mui/material/Typography' //文字元件

import Box from '@mui/material/Box' // 提供版面容器
import Paper from '@mui/material/Paper' // 提供白色卡片區域

import './App.css'
import { useState } from 'react'

const mockEmployees = [
  {
    employeeId: 'E12345',
    employeeEngName: 'Amy Chen',
    employeeChName: '陳小美',
    department: '資訊部',
  },
  {
    employeeId: 'E12789',
    employeeEngName: 'Annie Chen',
    employeeChName: '陳小明',
    department: '財務部',
  },
  {
    employeeId: 'E13579',
    employeeEngName: 'Leo Wang',
    employeeChName: '王小里',
    department: '倉儲部',
  },
  {
    employeeId: 'E24680',
    employeeEngName: 'David Lin',
    employeeChName: '林小達',
    department: '採購部',
  },
  {
    employeeId: 'E24681',
    employeeEngName: 'Ellis Lee',
    employeeChName: '李小易',
    department: '使用者部',
  },
]

function App(){ //declare top-layer of the react page

    function handleSearch() {
    //console.log('員工編號', employeeId) //做檢查用
    //console.log('員工姓名', employeeName)
    if(employeeId.trim() === '' && employeeName.trim() === '') {  {/* 判斷說除去調空白值之後是否為空值 if is null 那alert就會被執行 */}
      alert('請輸入員工編號與姓名')
      return
    }
    const matchedEmployees = mockEmployees.filter(employee => {
      const idMatch = employee.employeeId.toLowerCase().includes(employeeId.toLowerCase())
      const nameMatch = employee.employeeChName.toLowerCase().includes(employeeName.toLowerCase())
      return idMatch && nameMatch
    })
    if (matchedEmployees.length > 0) {
      const employee = matchedEmployees[0]
      alert(`查詢成功！\n員工編號: ${employee.employeeId}\n員工姓名: ${employee.employeeChName}\n部門: ${employee.department}`)
    } else {
      alert('查無此員工，請確認輸入資訊是否正確。')
    }

  }
  
  const [employeeId, setEmployeeId] = useState('')
  const [employeeName, setEmployeeName] = useState('')
  //const [searchError, setSearchError] = useState('')
  
  return(
      //sx 用來解決手機跟螢幕排版不一的問題
      //lg 用來讓內容可以變寬，可以呈現左右兩欄的設計 , py:6 加入上下兩欄的空間, text-align 同css表達文字靠左
    <Container maxWidth="lg" className="package-page" sx={{ py: 6, textAlign: 'left' }}>
      
      <Stack spacing={3} sx={{ paddingTop: 6 }}> {/* 垂直排列，元件間距為 3 */} 
       
        <Typography variant="h4"> {/* 使用 MUI 的 h4 標題樣式 */}
          包裹登記系統
        </Typography>

        <Box
          sx={{
            display: 'grid', // 使用 Grid 排版
            gridTemplateColumns: { //basic RWD define how web and mobile display
              xs: '1fr', // 手機使用單欄
              md: '1fr 1fr', // 桌面使用左右兩欄
            },
            gap: 3, // 兩欄之間保留間距
            alignItems: 'start', // 兩張卡片從頂部對齊
          }}
        >

          <Paper sx={{ p: 3 }}> {/* 左側卡片 */}
            {/* 員工查詢放這裡 */}
            <Stack spacing={2}> {/* 垂直排列，元件間距為 2 */}

              <TextField
                label="員工編號" // 輸入框標籤
                placeholder="例如：E12345" // 尚未輸入時顯示的提示
                fullWidth // 讓輸入框使用容器完整寬度
                value={employeeId}
                onChange={(e) => setEmployeeId(e.target.value)}
              />

              <TextField
                label="員工姓名"
                placeholder="例如：金恩澈"
                fullWidth
                value={employeeName}
                onChange={(event) => setEmployeeName(event.target.value)}
              />

              <Button 
                variant="contained"  
                size="large" 
                // fullWidth (滿版）
                sx={{ alignSelf: 'center' }} 
                onClick={handleSearch}>
                查詢員工
              </Button>
            </Stack>
          </Paper>

          <Paper sx={{ p: 3 }}> {/* 右側卡片 */}
            員工資訊與相機放這裡
          </Paper>

        </Box> 

      </Stack>

    </Container>
  )
}
export default App // 讓 main.jsx 可以 import 並顯示 App