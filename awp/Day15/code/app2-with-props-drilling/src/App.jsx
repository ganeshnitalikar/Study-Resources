import { useState } from 'react'
import './App.css'
import Counter1 from './components/Counter1'
import Counter2 from './components/Counter2'

function App() {
  const [counter, setCounter] = useState(0)

  return (
    <div>
      <Counter1
        counter={counter}
        setCounter={setCounter}
      />
      <hr />
      <Counter2
        counter={counter}
        setCounter={setCounter}
      />
    </div>
  )
}

export default App
