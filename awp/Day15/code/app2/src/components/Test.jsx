import React, { useContext } from 'react'
import { ThemeContext } from '../App'

function Test() {
  const { theme, setTheme } = useContext(ThemeContext)

  const onToggleTheme = () => {
    setTheme(theme == 'light' ? 'dark' : 'light')
  }

  const getBackgroundColor = () => {
    return theme == 'light' ? 'gray' : 'red'
  }

  return (
    <div>
      <h1>Test</h1>
      <h3>theme: {theme}</h3>
      <div
        style={{
          backgroundColor: getBackgroundColor(),
          width: 100,
          height: 100,
        }}
      ></div>
      <button onClick={onToggleTheme}>toggle theme</button>
    </div>
  )
}

export default Test
