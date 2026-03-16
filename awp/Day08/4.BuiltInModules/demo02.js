
const fs = require('fs')
console.log(typeof (fs))

function writeIntoMyFile() {
    console.log('File write started...')
    fs.writeFileSync('mydata.txt', "A software platform that is used to build scalable network applications.")
    console.log('File write completed...')
}

function readMyFile() {
    console.log('File read started')
    fs.readFile('mydata.txt', (error, data) => {
        console.log("data - " + data)
        console.log('File read completed')
    })
    // const data = fs.readFileSync("mydata.txt")
    // console.log("data - " + data)
    // console.log('File read completed')
}

function doCalculation() {
    console.log('calculation Started')
    const res = 236463278 * 6357324
    console.log("res - " + res)
    console.log('calculation finished')
}

//writeIntoMyFile()
readMyFile()
doCalculation()
console.log('finished')