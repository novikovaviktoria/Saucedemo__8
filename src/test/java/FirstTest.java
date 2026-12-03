import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.*;

public class FirstTest extends  BaseTest {

    @Test
    public void zipCode4Digits() throws InterruptedException {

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
}