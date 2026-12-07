import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.*;

public class FirstTest extends BaseTest {

    @Test
    public void loginUserLogin() throws InterruptedException {

        driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
        driver.findElement(By.xpath("//*[@id='password']")).sendKeys("secret_sauce");

        Thread.sleep(2000);
        driver.findElement(By.id("login-button")).click();
        Thread.sleep(2000);
        // видно
        boolean errorIsVisible = driver.findElement(By.xpath("//*[@data-test='error']")).isDisplayed();
        String errorText = driver.findElement(By.xpath("//*[@data-test='error']")).getText();

        assertTrue(errorIsVisible);
        // проверка текста сообщения
        assertEquals(errorText, "Epic sadface: Sorry, this user has been locked out.");
    }

    @Test
    public void correctLogin() throws InterruptedException {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.xpath("//*[@id='password']")).sendKeys("secret_sauce");
        Thread.sleep(2000);
        driver.findElement(By.id("login-button")).click();
        Thread.sleep(2000);

        String currentUrl = driver.getCurrentUrl();
        // строгое соответствие
        assertEquals(currentUrl, "https://www.saucedemo.com/inventory.html");
        assertTrue(currentUrl.contains("inventory.html"));

        // видно
        boolean pageTitleIsVisible = driver.findElement(By.xpath("//*[@data-test='title']")).isDisplayed();
        String errorText = driver.findElement(By.xpath("//*[@data-test='title']")).getText();

        assertTrue(pageTitleIsVisible);
        // проверка текста сообщения
        assertEquals(errorText, "Products");
    }

    @Test
    public void noLogin() throws InterruptedException {
        driver.findElement(By.id("user-name")).sendKeys("");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        Thread.sleep(2000);
        driver.findElement(By.cssSelector("input[value='Login']")).click();
        Thread.sleep(2000);
        boolean errorIsVisible = driver.findElement(By.xpath("//*[@data-test='error']")).isDisplayed();
        String errorText = driver.findElement(By.xpath("//*[@data-test='error']")).getText();

        assertTrue(errorIsVisible);
        assertEquals(errorText, "Epic sadface: Username is required");
    }

    @Test
    public void noPasswordLogin() throws InterruptedException {
        driver.findElement(By.id("user-name")).sendKeys("performance_glitch_user");
        driver.findElement(By.id("password")).sendKeys("");
        Thread.sleep(2000);
        driver.findElement(By.cssSelector("input[value='Login']")).click();
        Thread.sleep(2000);
        boolean errorIsVisible = driver.findElement(By.xpath("//*[@data-test='error']")).isDisplayed();
        String errorText = driver.findElement(By.xpath("//*[@data-test='error']")).getText();

        assertTrue(errorIsVisible);
        assertEquals(errorText, "Epic sadface: Password is required");
    }

    @Test
    public void invalidUser() throws InterruptedException {
        driver.findElement(By.id("user-name")).sendKeys("Standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        Thread.sleep(2000);
        driver.findElement(By.cssSelector("input[value='Login']")).click();
        Thread.sleep(2000);
        boolean errorIsVisible = driver.findElement(By.xpath("//*[@data-test='error']")).isDisplayed();
        String errorText = driver.findElement(By.xpath("//*[@data-test='error']")).getText();

        assertTrue(errorIsVisible);
        assertEquals(errorText, "Epic sadface: Username and password do not match any user in this service");
    }
}