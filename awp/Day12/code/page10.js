// map:
// - map is used for transformation of values of an array
// - used when there is no selection required

function function1() {
  // array of numbers
  const numbers = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]

  // get square of each number
  for (const number of numbers) {
    console.log(`square of ${number} = ${number ** 2}`)
  }
}

// function1()

function function2() {
  // array of numbers
  const numbers = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]

  // get square of each number and collect them in an array
  const squares = []
  for (const number of numbers) {
    squares.push(number ** 2)
  }
  console.log(`numbers = ${numbers}`)
  console.log(`squares = ${squares}`)
}

// function2()

function function3() {
  // array of numbers
  const numbers = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]

  // get square of each number
  const squares = numbers.map((number) => {
    return number ** 2
  })

  console.log(`numbers = ${numbers}`)
  console.log(`squares = ${squares}`)
}

// function3()

function function4() {
  // array of numbers
  const numbers = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]

  // get square of each number
  const squares = numbers.map((number) => number ** 2)

  console.log(`numbers = ${numbers}`)
  console.log(`squares = ${squares}`)
}

// function4()

function function5() {
  // array of objects
  const persons = [
    { name: 'person1', address: 'pune', age: 10, email: 'person1@test.com' },
    { name: 'person2', address: 'karad', age: 11, email: 'person2@test.com' },
    { name: 'person3', address: 'satara', age: 12, email: 'person3@test.com' },
    { name: 'person4', address: 'nashik', age: 13, email: 'person4@test.com' },
    { name: 'person5', address: 'mumbai', age: 14, email: 'person5@test.com' },
  ]

  // get name and age of every person
  // select name, age from persons;
  const newPersons = persons.map((person) => {
    return { name: person['name'], age: person['age'] }
  })
  console.log(`new persons list = `, newPersons)
}

function5()
