package web.service;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestStemGameFunctional {

    private WebDriver driver;

    @Before
    public void setup() {
        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\sramn\\OneDrive\\Desktop\\chromedriver.exe");

        driver = new ChromeDriver();
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private void pause() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private void openLoginPage() {
        driver.get("http://127.0.0.1:8081/login");
        pause();
    }

    private void performLogin(String username, String password, String dob) {
        WebElement userField = driver.findElement(By.id("username"));
        userField.clear();
        userField.sendKeys(username);

        WebElement passField = driver.findElement(By.id("passwd"));
        passField.clear();
        passField.sendKeys(password);

        WebElement dobField = driver.findElement(By.id("dob"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].value = arguments[1];", dobField, dob);

        driver.findElement(By.cssSelector("[type=submit]")).click();
        pause();
    }

    private void loginSuccessfully() {
        openLoginPage();
        performLogin("ahsan", "ahsan_pass", "1990-01-01");
    }

    @Test
    public void testValidLogin() {
        loginSuccessfully();
        Assert.assertTrue(driver.getPageSource().contains("Question 1"));
    }

    @Test
    public void testInvalidLogin() {
        openLoginPage();
        performLogin("wrong", "wrong", "1990-01-01");
        Assert.assertTrue(driver.getPageSource().contains("Incorrect credentials"));
    }

    @Test
    public void testQ1CorrectFlow() {
        loginSuccessfully();

        driver.findElement(By.id("number1")).sendKeys("2");
        driver.findElement(By.id("number2")).sendKeys("3");
        driver.findElement(By.id("result")).sendKeys("5");
        driver.findElement(By.cssSelector("[type=submit]")).click();
        pause();

        Assert.assertTrue(driver.getPageSource().contains("Question 2"));
    }

    @Test
    public void testQ1WrongAnswer() {
        loginSuccessfully();

        driver.findElement(By.id("number1")).sendKeys("2");
        driver.findElement(By.id("number2")).sendKeys("3");
        driver.findElement(By.id("result")).sendKeys("9");
        driver.findElement(By.cssSelector("[type=submit]")).click();
        pause();

        Assert.assertTrue(driver.getPageSource().contains("Wrong answer, try again"));
    }

    @Test
    public void testFullGameFlow() {
        loginSuccessfully();

        // Q1
        driver.findElement(By.id("number1")).sendKeys("2");
        driver.findElement(By.id("number2")).sendKeys("3");
        driver.findElement(By.id("result")).sendKeys("5");
        driver.findElement(By.cssSelector("[type=submit]")).click();
        pause();

        // Q2
        driver.findElement(By.id("number1")).sendKeys("8");
        driver.findElement(By.id("number2")).sendKeys("5");
        driver.findElement(By.id("result")).sendKeys("3");
        driver.findElement(By.cssSelector("[type=submit]")).click();
        pause();

        // Q3
        driver.findElement(By.id("number1")).sendKeys("3");
        driver.findElement(By.id("number2")).sendKeys("4");
        driver.findElement(By.id("result")).sendKeys("12");
        driver.findElement(By.cssSelector("[type=submit]")).click();
        pause();

        Assert.assertTrue(driver.getPageSource().contains("Congratulations"));
    }
}