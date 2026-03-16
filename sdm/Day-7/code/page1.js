// Builder: used to launch the required browser
// Browser: used to provide the selection of browser
// By: used to find an element
// Key: used to provide selection of keys
const { Builder, Browser, By, Key } = require('selenium-webdriver')

async function sleep(ms) {
  // wait till the ms sleep is over
  return new Promise((resolver) => setTimeout(resolver, ms))
}

async function program1() {
  // create the browser instance of Firefox
  const driver = await new Builder().forBrowser(Browser.FIREFOX).build()
  try {
    // browse the google.com website inside the browser
    await driver.get('https://www.google.com')

    // wait for 5 seconds
    await sleep(5000)
  } catch (ex) {
    console.log(`exception: `, ex)
  } finally {
    // close the browser
    await driver.quit()
  }
}

program1()
