// Import the module http in your server
const http = require('http')

// use the module to create the server by calling the fun createServer()
/// createServer returns the object of a server that is created 
const server = http.createServer((req, res) => {
    console.log(`method - ${req.method} , url - ${req.url}`)
    console.log('Welcome to Backend Server')
    res.end("HI From backend Server")
})

// to start the server that is created use the method listen
server.listen(4000, 'localhost', () => {
    console.log('Server started at port 4000')
})

