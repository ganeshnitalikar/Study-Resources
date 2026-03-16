const express = require('express')
const pool = require('../utils/db')
const result = require('../utils/result')

const router = express.Router()

router.get('/', (req, res) => {
    const sql = `SELECT * FROM users`
    pool.query(sql, (error, data) => {
        res.send(result.createResult(error, data))
    })
})

router.post('/', (req, res) => {
    // const body = req.body
    // console.log(body)

    //Object Destructuring
    const { name, email, password, mobile, city } = req.body

    const sql = `INSERT INTO users(name,email,password,mobile,city) 
    VALUES('${name}','${email}','${password}','${mobile}','${city}')`

    //console.log(sql)
    // res.send()

    pool.query(sql, (error, data) => {
        if (data)
            res.send(data)
        else
            res.send(error)
    })
})

router.put('/', (req, res) => {
    const { uid, mobile, city } = req.body
    const sql = `UPDATE users SET mobile = '${mobile}' , city='${city}' WHERE uid = ${uid}`
    console.log(sql)
    pool.query(sql, (error, data) => {
        res.send(result.createResult(error, data))
    })
})

router.delete('/:id', (req, res) => {
    const uid = req.params.id
    const sql = `DELETE FROM users WHERE uid = ${uid}`
    // console.log(sql)
    pool.query(sql, (error, data) => {
        res.send(result.createResult(error, data))
    })
})

module.exports = router