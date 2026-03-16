const { Builder, Browser, By, Key } = require('selenium-webdriver')

async function sleep(seconds) {
  return new Promise((resolver) => setTimeout(resolver, seconds * 1000))
}

async function program() {
  // create browser instance
  const driver = await new Builder().forBrowser(Browser.FIREFOX).build()

  try {
    // visit the required url
    await driver.get(
      'file:///Volumes/MyData/Sunbeam/2025/august/dac/pune/sdm/Day-7/code/test.html'
    )

    // sleep for 2 seconds
    await sleep(2)

    // get reference of email and password inputs
    const inputEmail = await driver.findElement(By.id('email'))
    const inputPassword = await driver.findElement(By.id('password'))

    // enter email and password
    await inputEmail.sendKeys('test2@test.com')
    await inputPassword.sendKeys('test')

    // sleep for 2 seconds
    await sleep(2)

    // get the reference of login button
    const buttonLogin = await driver.findElement(By.id('login'))

    // click the button
    buttonLogin.click()

    // sleep for 2 seconds
    await sleep(2)

    // get the reference of result div tag
    const divResult = await driver.findElement(By.id('result'))
    console.log(`status - ${await divResult.getText()}`)

    // sleep for 2 seconds
    await sleep(2)
  } catch (ex) {
    console.log(`exception: `, ex)
  } finally {
    // close the browser
    await driver.quit()
  }
}

program()
