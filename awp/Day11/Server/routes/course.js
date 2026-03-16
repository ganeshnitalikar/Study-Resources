const express = require('express')
const multer = require('multer')
const fs = require('fs')

const pool = require('../utils/db')
const result = require('../utils/result')

const router = express.Router()
const upload = multer({ dest: 'images/' })

router.post('/add', upload.single('courseImage'), (req, res) => {
    const { name, description, fees } = req.body
    const { originalname, path } = req.file
    fs.rename(path, 'images/' + originalname, (error) => { })
    const sql = `INSERT INTO courses(name,description,fees,image) VALUES(?,?,?,?)`
    pool.query(sql, [name, description, fees, originalname], (error, data) => {
        res.send(result.createResult(error, data))
    })
})

router.get('/', (req, res) => {
    const sql = `SELECT * FROM courses`
    pool.query(sql, (error, data) => res.send(result.createResult(error, data)))
})

module.exports = router