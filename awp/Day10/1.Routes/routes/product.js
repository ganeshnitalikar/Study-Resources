const express = require('express')

const router = express.Router()

router.get('/', (req, res) => {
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