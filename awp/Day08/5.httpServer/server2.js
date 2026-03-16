const http = require('http')

const server = http.createServer((req, res) => {
    const method = req.method
    const url = req.url
    if (url == '/user' && method == 'GET') {
        res.end("User Data")
    }
    else if (url == '/user' && method == 'POST') {
        res.end("Added the User Data")
    }
    else if (url == '/user' && method == 'PUT') {
        res.end("User Updated")
    }
    else if (url == '/user' && method == 'DELETE') {
        res.end("User Deleted")
    }
    else if (url == '/product' && method == 'GET') {
        res.end("Product Data")
    }
    else if (url == '/product' && method == 'POST') {
        res.end("Added the Product Data")
    }
    else if (url == '/product' && method == 'PUT') {
        res.end("Product Updated")
    }
    else if (url == '/product' && method == 'DELETE') {
        res.end("Product Deleted")
    }

    else {
        res.end("Use the correct API")
    }

})

server.listen(4000, 'localhost', () => {
    console.log('Server started at port 4000')
})