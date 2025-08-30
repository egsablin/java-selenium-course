package part1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ShouldFailTest {
    WebDriver driver;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://dashboard.commboost.ru");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void testLoginToApplication() throws InterruptedException {
        Thread.sleep(2000);
        WebElement loginInput = driver.findElement(By.name("email"));
        loginInput.sendKeys("admin@commboost.ru");
        WebElement passwordInput = driver.findElement(By.name("password"));
        passwordInput.sendKeys("a11PHMe0@5@xkSCU");
        var loginButton = driver.findElement(By.xpath("//button[normalize-space()='Войти']"));
        loginButton.click();
        Thread.sleep(5000);
        String actualResult = driver.findElement(By.tagName("h1")).getText();
        String expectedResult = "Общая статистика";

        Assert.assertNotEquals(actualResult, expectedResult);
    }

}
