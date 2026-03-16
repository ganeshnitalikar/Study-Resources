const express = require('express')
const pool = require('../utils/db')
const result = require('../utils/result')

const router = express.Router()

router.get('/', (req, res) => {
    const sql = `SELECT * FROM product`
    pool.query(sql, (error, data) => {
        res.send(result.createResult(error, data))
    })
    res.send('product get from router')
})
router.post('/', (req, res) => {
    res.send('product post from router')
})
router.put('/', (req, res) => {
    res.send('product put from router')
})
router.delete('/', (req, res) => {
    res.send('product delete from router')
})

module.exports = router