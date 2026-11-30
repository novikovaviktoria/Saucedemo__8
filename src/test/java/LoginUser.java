import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginUser {

    @Test
    public void OpenPageForDigits() throws InterruptedException {
        WebDriver browser = new EdgeDriver();
        browser.get("https://www.saucedemo.com");
        // Thread.sleep(2000);
        browser.findElement(By.id("user-name")).sendKeys("locked_out_user");
        browser.findElement(By.xpath("//*[@id='password']")).sendKeys("secret_sauce");
        browser.findElement(By.id("login-button")).click();
        // видно
        boolean errorIsVisible = browser.findElement(By.xpath("//*[@data-test='error']")).isDisplayed();
        String errorText = browser.findElement(By.xpath("//*[@data-test='error']")).getText();
        assertTrue(errorIsVisible);
        // проверка текста сообщения
        assertEquals(errorText, "Epic sadface: Sorry, this user has been locked out.");
        browser.quit();
    }
}