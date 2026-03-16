const express = require('express')

const app = express()

const users = [
    {
        "uid": 1,
        "name": 'anil',
        "age": 35
    }, {
        "uid": 2,
        "name": 'mukesh',
        "age": 40
    }, {
        "uid": 3,
        "name": 'ramesh',
        "age": 45
    }, {
        "uid": 4,
        "name": 'suresh',
        "age": 50
    }, {
        "uid": 5,
        "name": 'ram',
        "age": 55
    }
]

const products = [
    {
        "pid": 1,
        "name": 'Pen',
        "price": 20
    }, {
        "pid": 2,
        "name": 'Pencil',
        "price": 10
    }, {
        "pid": 3,
        "name": 'Book',
        "price": 50
    }, {
        "pid": 4,
        "name": 'Eraser',
        "price": 5
    }
]

//route
app.get('/', (req, res) => {
    console.log('Express backend called')
    res.send('Hello from server')
})

//route for user
app.get('/user', (req, res) => {
    // Todo- send the json object with property status and data
    // to check on client side. Also add the header
    res.send(users)
})

app.post('/user', (req, res) => {
    res.send('User Post Method')
})

app.put('/user', (req, res) => {
    res.send('User Put Method')
})

app.delete('/user', (req, res) => {
    res.send('User Delete Method')
})

//routes for products
app.get('/product', (req, res) => {
    res.setHeader('Access-Control-Allow-Origin', '*')
    const body = {
        status: 'success',
        data: products
    }
    res.send(body)
})

app.post('/product', (req, res) => {
    res.send('Product POST Method')
})
app.put('/product', (req, res) => {
    res.send('Product PUT Method')
})
app.delete('/product', (req, res) => {
    res.send('Product DELETE Method')
})

app.listen(4500, 'localhost', () => {
    console.log('Server started at port 4000')
})