const express = require('express')
const userRouter = require('./routes/user')
const productRouter = require('./routes/product')

const app = express()

//middleware
// It is a function that executes for every single incoming request
// app.use((req, res, next) => {
//     console.log('Middleware called')
//     next()
// })

// Middleware
app.use('/user', userRouter)
app.use('/product', productRouter)



app.listen(4000, 'localhost', () => {
    console.log('server started at port 4000')
})