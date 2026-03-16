const express = require('express')

// It is an object used to add multiple routes
const router = express.Router()



router.get('/', (req, res) => {
    res.send('user get from router')
})

// login
router.post('/signin', (req, res) => {
    res.send('user post(login) from router')

})

//insert
router.post('/signup', (req, res) => {
    res.send('user post(insert) from router')
})

router.put('/', (req, res) => {
    res.send('user put from router')
})

router.delete('/', (req, res) => {
    res.send('user delete from router')
})

module.exports = router