package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class LoginTest extends BaseTest {

    @ParameterizedTest(name = "Проверка входа: логин {0} и пароль {1}")
    @CsvSource({
            "locked_out_user, secret_sauce, 'Epic sadface: Sorry, this user has been locked out.'",
            "Standard_user, secret_sauce, 'Epic sadface: Username and password do not match any user in this service'",
            "performance_glitch_user, '', 'Epic sadface: Password is required'",
            " '', secret_sauce, 'Epic sadface: Username is required'"})

    public void loginUserLogin(String username, String password, String expectedError) {
        loginPage.open();
        loginPage.login(username, password);
        assertTrue(loginPage.errorMsgVisible());
        assertEquals(loginPage.getErrorMsgText(), expectedError);
    }

    @Test
    public void correctLogin() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        assertEquals(productsPage.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
        assertTrue(productsPage.getCurrentUrl().contains("inventory.html"));

        assertTrue(productsPage.pageTitleVisible());
        assertEquals(productsPage.getTitleText(), "Products");
    }

    @Test
    @DisplayName("Добавление одного товара в корзину")
    public void SuccessfullyAddToCart() {
        loginPage.authorizateUser("standard_user", "secret_sauce");
        productsPage.addToCart();
        assertTrue(productsPage.badgeIsVisible());
        assertEquals(productsPage.getBadgeInCart(), "1");
    }
}
