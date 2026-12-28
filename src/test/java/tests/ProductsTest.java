package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ProductsTest extends BaseTest {
    List<String> goodsList =
            List.of("Sauce Labs Bike Light",
                    "Sauce Labs Bolt T-Shirt",
                    "Test.allTheThings() T-Shirt (Red)");

    @BeforeEach
    public void loginUser() {
        loginPage.authorizeUser();
    }

    @Test
    @DisplayName("Добавление одного товара в корзину")
    @Tag("Positive")
    public void addOneProductToCart() {
        productsPage.addProductToCart(goodsList.get(0));

        assertTrue(productsPage.cartCounterIsVisible());
        assertEquals("1", productsPage.getCartCounterValue());
    }

    @Test
    @DisplayName("Добавление нескольких товаров в корзину")
    @Tag("Positive")
    public void addSeveralProductsToCart() {
        productsPage.addSeveralProductsToCart(goodsList);
        assertTrue(productsPage.cartCounterIsVisible());
        assertEquals(String.valueOf(goodsList.size()), productsPage.getCartCounterValue());
        productsPage.clickCartIcon();
        assertTrue(cartPage.pageTitleVisible());
        assertEquals(goodsList, cartPage.getProductsNames());
        assertTrue(cartPage.getProductsNames().contains("Sauce Labs Bolt T-Shirt"));
    }

    @Test
    @DisplayName("Проверка цвета счетчика корзины")
    public void checkCartCounterColor() {
        productsPage.addProductToCart(goodsList.get(0));
        assertEquals("rgba(255, 255, 255, 1)", productsPage.getCartCounterColor("color"));
        assertEquals("rgba(226, 35, 26, 1)", productsPage.getCartCounterColor("background-color"));
    }
}
