const express = require('express')
const bcrypt = require('bcrypt')
const pool = require('../utils/db')
const router = express.Router()

const saltRounds = 10

router.post('/register', (req, res) => {
    const { name, email, password, mobile, city } = req.body
    const sql = `INSERT INTO users(name, email, password, mobile, city) VALUES(?,?,?,?,?)`
    bcrypt.hash(password, saltRounds)
        .then((hashPassword) => {
            //console.log(hashPassword)
            pool.query(sql, [name, email, hashPassword, mobile, city], (error, data) => {
                if (data)
                    res.send({ status: "success", data })
                else
                    res.send({ status: "error", error })
            })
        })
        .catch((error) => {
            res.send({ status: "error", error })
        })
})


router.post('/login', (req, res) => {
    const { email, password } = req.body
    const sql = `SELECT * FROM users WHERE email = ?`
    pool.query(sql, [email], (error, data) => {
        if (data != '') {
            const user = data[0]
            bcrypt.compare(password, user.password)
                .then((result) => {
                    if (result)
                        res.send({ status: "success", data })
                    else
                        res.send({ status: "error", error: 'Invalid password' })
                })
        } else
            res.send({ status: "error", error: 'Invalid email' })
    })
})

module.exports = router