package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ProductsPage extends BasePage {
    private static final String ADD_TO_CART =
            "//*[text()='%s']//ancestor::div[@class='inventory_item']//child::button[text()='Add to cart']";
    private final By title = By.cssSelector(DATA_TEST_PATTERN.formatted("title"));
    private final By badge = By.cssSelector(DATA_TEST_PATTERN.formatted("shopping-cart-badge"));
    private final By cartIcon =
            By.cssSelector(DATA_TEST_PATTERN.formatted("shopping-cart-link"));

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean pageTitleVisible() {
        return driver.findElement(title).isDisplayed();
    }

    public String getTitleText() {
        return driver.findElement(title).getText();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public void addProductToCart(String productName) {
        By addToCartButton = By.xpath(ADD_TO_CART.formatted(productName));
        driver.findElement(addToCartButton).click();
    }

    public void addMultipleToCart(List<String> productList) {
        for (String product : productList) {
            addProductToCart(product);
        }
    }

    public boolean cartCounterIsVisible() {
        return driver.findElement(badge).isDisplayed();
    }

    public String getCartCounterValue() {
        return driver.findElement(badge).getText();
    }

    public String getCartCounterColor(String color) {
        return driver.findElement(badge).getCssValue(color);
    }

    public void clickCartIcon() {
      //  driver.findElement(badge).click();
        driver.findElement(cartIcon).click();
    }
}
