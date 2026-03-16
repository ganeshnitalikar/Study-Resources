const express = require('express')
const userRouter = require('./routes/user')
const userRouter2 = require('./routes/user2')

const app = express()

// middleware
app.use(express.json())
//app.use('/user', userRouter)
app.use('/user', userRouter2)

app.listen(4000, 'localhost', () => {
    console.log('server started at port 4000')
})