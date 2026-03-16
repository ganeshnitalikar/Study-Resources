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



module.exports = { add, sub, mul: multiplication }