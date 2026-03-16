const express = require('express')
const bcrypt = require('bcrypt')
const pool = require('../utils/db')
const router = express.Router()

const saltRounds = 10

router.post('/register', async (req, res) => {
    const { name, email, password, mobile, city } = req.body
    const sql = `INSERT INTO users(name, email, password, mobile, city) VALUES(?,?,?,?,?)`
    try {
        const hashPassword = await bcrypt.hash(password, saltRounds)
        pool.query(sql, [name, email, hashPassword, mobile, city], (error, data) => {
            if (data)
                res.send({ status: 'success', data })
            else
                res.send({ status: 'error', error })
        })
    } catch (error) {
        res.send({ status: "error", error: 'Not able to register' })
    }
})



router.post('/login', (req, res) => {
    const { email, password } = req.body
    const sql = `SELECT * FROM users WHERE email = ?`
    pool.query(sql, [email], async (error, data) => {
        if (data != '') {
            const user = data[0]
            const result = await bcrypt.compare(password, user.password)
            if (result) {
                const userdata = {
                    uid: user.uid,
                    name: user.name,
                    email: user.email
                }
                res.send({ status: "success", data: userdata })
            }
            else
                res.send({ status: "error", error: 'Invalid password' })

        }
        else
            res.send({ status: "error", error: 'Invalid email' })

    })

})

module.exports = router