const http = require('http')

const users = [
    {
        "uid": 1,
        "name": "anil",
        "age": 35
    },
    {
        "uid": 2,
        "name": "mukesh",
        "age": 40
    }, {
        "uid": 3,
        "name": "ramesh",
        "age": 45
    }, {
        "uid": 4,
        "name": "suresh",
        "age": 50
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
    }
]

const server = http.createServer((req, res) => {
    const method = req.method
    const url = req.url

    if (url == '/user') {
        if (method == 'GET') {
            res.end(JSON.stringify(users))
        }
        else if (method == 'POST') {
            res.end("Added the User Data")
        }
        else if (method == 'PUT') {
            res.end("User Updated")
        }
        else if (method == 'DELETE') {
            res.end("User Deleted")
        }
    }
    else if (url == '/product') {
        if (method == 'GET') {
            res.end(JSON.stringify(products))
        }
        else if (method == 'POST') {
            res.end("Added the Product Data")
        }
        else if (method == 'PUT') {
            res.end("Product Updated")
        }
        else if (method == 'DELETE') {
            res.end("Product Deleted")
        }

    }
    else {
        res.end("Use the correct API")
    }

})

server.listen(4000, 'localhost', () => {
    console.log('Server started at port 4000')
})