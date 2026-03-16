function add(n1, n2) {
    const res = n1 + n2
    console.log(`Addition - ${res}`)
}

function sub(n1, n2) {
    const res = n1 - n2
    console.log(`Substraction - ${res}`)
}

function multiplication(n1, n2) {
    const res = n1 * n2
    console.log(`Multipllication - ${res}`)
}


const PI = 3.14

module.exports.add = add
module.exports.sub = sub
module.exports.mul = multiplication