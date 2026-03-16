console.log('start')

function add(n1, n2) {
    console.log('Addition -')
    return n1 + n2
}

function executer(n1, n2, fn) {
    console.log('Inside Executer - ')
    const res = fn(n1, n2)
    console.log('Result - ' + res)
}

function doExtremCalculation() {
    console.log('Extreme Calculation')
    const res = 7236487 * 4326854783
    console.log('Calculation - ' + res)
}

Promise.resolve().then(() => {
    console.log('Inside Promise')
})

executer(10, 20, add)
doExtremCalculation()

console.log('finish')