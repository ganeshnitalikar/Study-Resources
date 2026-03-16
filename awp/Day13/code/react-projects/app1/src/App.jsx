import './App.css'

// import Person from './components/Person/Person'
import MyPerson from './components/Person/Person'

// import { Car, pi } from './components/Car/Car'
import { Car as MyCar, pi as PI } from './components/Car/Car'

// import { Car } from './components/Car/Car'
// import { pi } from './components/Car/Car'

function App() {
  const person = {
    name: 'person1',
    age: 20,
    city: 'pune',
  }

  const car = {
    model: 'triber',
    company: 'renault',
    price: 10,
  }

  return (
    <div>
      <h3>App Component</h3>
      <MyPerson
        name={person.name}
        age={person.age}
        city={person.city}
      />
      <hr />
      <MyCar
        model={car.model}
        company={car.company}
        price={car.price}
      />
      <hr />
      <div>PI = {PI}</div>
    </div>
  )
}

export default App
