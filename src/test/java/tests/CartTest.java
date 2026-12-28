package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CartTest extends BaseTest {
    List<String> goodsList =
            List.of("Sauce Labs Bike Light",
                    "Sauce Labs Bolt T-Shirt",
                    "Test.allTheThings() T-Shirt (Red)");

    @BeforeEach
    public void addProductsAndClickCart() {
        loginPage.authorizeUser();
        productsPage.addSeveralProductsToCart(goodsList);
        productsPage.clickCartIcon();
    }

    @Test
    @DisplayName("Перечень продуктов в корзине соответствует добавленному")
    public void productsAddedToCart() {
        assertTrue(cartPage.pageTitleVisible());
        assertEquals("Your Cart", cartPage.getTitleText());
        assertEquals(goodsList, cartPage.getProductsNames());
        assertTrue(cartPage.getProductsNames().equals(goodsList));
    }

    @Test
    @DisplayName("Проверка цвета кнопки Checkout")
    public void checkCheckoutButtonColor() {
        assertTrue(cartPage.checkoutButtonIsVisible());
        assertEquals("Checkout", cartPage.checkoutButtonText());
        assertEquals("rgba(19, 35, 34, 1)", cartPage.checkoutButtonColor("color"));
        assertEquals("rgba(61, 220, 145, 1)", cartPage.checkoutButtonColor("background-color"));
    }
}
