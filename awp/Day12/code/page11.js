// filter
// - used to filter the array based on a condition

function function1() {
  // array of numbers
  const numbers = [1, 5, 3, 7, 8, 9, 4, 10]

  // find the even numbers
  const evenNumbers = []
  for (const number of numbers) {
    if (number % 2 == 0) {
      evenNumbers.push(number)
    }
  }
  console.log(`even numbers: `, evenNumbers)
}

// function1()

function function2() {
  // array of numbers
  const numbers = [1, 5, 3, 7, 8, 9, 4, 10]

  // find even numbers
  const evenNumbers = numbers.filter((number) => {
    return number % 2 == 0
  })
  console.log(`even numbers = `, evenNumbers)
}

// function2()

function function3() {
  // array of numbers
  const numbers = [1, 5, 3, 7, 8, 9, 4, 10]

  // find even numbers
  const evenNumbers = numbers.filter((number) => number % 2 == 0)
  console.log(`even numbers = `, evenNumbers)
}

// function3()

function function4() {
  // array of objects
  const persons = [
    { name: 'person1', address: 'pune', age: 10, email: 'person1@test.com' },
    { name: 'person2', address: 'karad', age: 11, email: 'person2@test.com' },
    { name: 'person3', address: 'satara', age: 19, email: 'person3@test.com' },
    { name: 'person4', address: 'nashik', age: 23, email: 'person4@test.com' },
    { name: 'person5', address: 'mumbai', age: 14, email: 'person5@test.com' },
  ]

  // find the persons eligible for voting
  // select * from persons where age >= 18;
  const personsEligibleForVoting = persons.filter(
    (person) => person['age'] >= 18
  )
  console.log(`persons eligible for voting: `, personsEligibleForVoting)
}

// function4()

function function5() {
  // array of objects
  const persons = [
    { name: 'person1', address: 'pune', age: 10, email: 'person1@test.com' },
    { name: 'person2', address: 'karad', age: 11, email: 'person2@test.com' },
    { name: 'person3', address: 'satara', age: 19, email: 'person3@test.com' },
    { name: 'person4', address: 'nashik', age: 23, email: 'person4@test.com' },
    { name: 'person5', address: 'mumbai', age: 14, email: 'person5@test.com' },
  ]

  // find the name and address of persons eligible for voting
  // select name, address from persons where age >= 18;
  const personsAllInfoEligibleForVoting = persons.filter(
    (person) => person['age'] >= 18
  )

  const personsEligibleForVoting = personsAllInfoEligibleForVoting.map(
    (person) => {
      return { name: person['name'], address: person['address'] }
    }
  )
  console.log(`persons eligible for voting: `, personsEligibleForVoting)
}

function5()
