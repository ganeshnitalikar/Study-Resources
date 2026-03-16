const http = require('http')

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

const server = http.createServer((req, res) => {
    const method = req.method
    const url = req.url
    res.setHeader('content-type', 'text/html')
    // allow the requests from all the origins
    res.setHeader('Access-Control-Allow-Origin', '*')

    if (url == '/user') {
        if (method == 'GET') {
            const body = {
                "status": "success",
                "data": users
            }
            res.setHeader('content-type', 'application/json')
            res.end(JSON.stringify(body))
        } else if (method == 'POST') {
            res.end('<h1>User POST Method</h1>')
        }
        else if (method == 'PUT') {
            res.end('<h1>User PUT Method</h1>')
        }
        else if (method == 'DELETE') {
            res.end('<h1>User DELETE Method</h1>')
        }
    }
    else if (url == '/product') {
        if (method == 'GET') {
            const body = {
                status: 'success',
                data: products
            }
            res.setHeader('content-type', 'application/json')
            res.end(JSON.stringify(body))
        } else if (method == 'POST') {
            res.end('<h1>Product POST Method</h1>')
        }
        else if (method == 'PUT') {
            res.end('<h1>Product PUT Method</h1>')
        }
        else if (method == 'DELETE') {
            res.end('<h1>Product DELETE Method</h1>')
        }
    }
    else {
        // res.setHeader('content-type', 'text/plain')
        res.setHeader('content-type', 'text/html')
        //res.setHeader('content-type', 'application/json')
        //res.end('Invalid Path')
        res.end('<h1>Invalid Path</h1>')
        //res.end('{error : Invalid Path}')

        // Write the contents into the response first and then send
        // res.write('<h1>Hello</h1>')
        // res.write('<h2>user,</h2>')
        //res.end()
    }
})

server.listen(4500, 'localhost', () => {
    console.log('server strted at port 4500')
})