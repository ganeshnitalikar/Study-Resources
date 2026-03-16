import { createContext, useState } from 'react'
import './App.css'
import Counter1 from './components/Counter1'
import Counter2 from './components/Counter2'
import Counter3 from './components/Counter3'
import Test from './components/Test'

// create a context to share the information
// this will create an empty context object
export const CounterContext = createContext()

export const ThemeContext = createContext()

function App() {
  const [counter, setCounter] = useState(0)
  const [theme, setTheme] = useState('light')

  return (
    <div>
      {/* share the counter and setCounter with both the child components */}
      <ThemeContext.Provider value={{ theme, setTheme }}>
        <CounterContext.Provider value={{ counter, setCounter }}>
          <Counter1 />
          <hr />
          <Counter2 />
          <hr />
          <Counter3 />
        </CounterContext.Provider>

        <Test />
      </ThemeContext.Provider>
    </div>
  )
}

export default App
