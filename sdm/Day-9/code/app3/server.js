const express = require('express')

const app = express()

app.get('/', (request, response) => {
  response.send('welcome to express application v2.0')
})

app.get('/v1', (request, response) => {
  response.send('this is v1')
})

app.get('/v2', (request, response) => {
  response.send('this is v2')
})

app.listen(4000, '0.0.0.0', () => {
  console.log(`server started on port 4000`)
})
