const express = require('express')
const pool = require('../utils/db')
const router = express.Router()

router.post('/register', (req, res) => {
    const { name, email, password, mobile, city } = req.body
    // const sql = `INSERT INTO users(name,email,password,mobile,city)
    // VALUES ('${name}','${email}','${password}','${mobile}','${city}')`

    const sql = `INSERT INTO users(name, email, password, mobile, city) VALUES(?,?,?,?,?)`
    pool.query(sql, [name, email, password, mobile, city], (error, data) => {
        if (data)
            res.send({ status: 'success', data })
        else
            res.send({ status: 'error', error })
    })
})

router.post('/login', (req, res) => {
    const { email, password } = req.body
    // This type of queries can cause sql injection and hence are unsafe to use
    // instead of writing queries using string concatination use prepared starements
    //const sql = `SELECT * FROM users WHERE email = '${email}' AND password = '${password}'`
    //console.log(sql)

    const sql = `SELECT * FROM users WHERE email = ? AND password = ?`
    pool.query(sql, [email, password], (error, data) => {
        if (data != '')
            res.send({ status: "success", data })
        else
            res.send({ status: "error", error: 'Invalid email or password' })
    })
})



module.exports = router