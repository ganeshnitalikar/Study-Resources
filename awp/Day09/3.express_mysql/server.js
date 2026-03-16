const express = require('express')
const mysql = require('mysql2')

const pool = mysql.createPool({
    host: 'localhost',
    user: 'root',
    password: 'root',
    database: 'dac_db',
})

const app = express()

app.get('/user', (req, res) => {
    res.setHeader('Access-Control-Allow-Origin', '*')
    const sql = 'SELECT * FROM user'
    pool.query(sql, (error, data) => {
        //console.log(data)
        //console.log('error - ' + error)
        if (data)
            res.send({ status: "success", data })
        else
            res.send({ status: "error", error })
    })
})

app.get('/product', (req, res) => {
    res.setHeader('Access-Control-Allow-Origin', '*')
    const sql = 'SELECT * FROM product'
    pool.query(sql, (error, data) => {
        if (data)
            res.send({ status: "success", data })
        else
            res.send({ status: "error", error })

    })

})

app.listen(4000, 'localhost', () => {
    console.log('server started at port 4000')
})