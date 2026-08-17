package Tests;

import Base.BaseTest;
import Constants.FilePaths;
import Utilities.ExcelReader;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

public class CheckoutTest extends BaseTest {

    @Test
    public void checkoutTest() {

        Map<String, String> login = ExcelReader.getRowData(
                FilePaths.LOGIN_DATA,
                "Sheet1",
                1
        );

        Map<String, String> product = ExcelReader.getRowData(
                FilePaths.PRODUCT_DATA,
                "Sheet1",
                1
        );

        // Login
        pages.homePage().clickSignupLogin();

        pages.loginPage().login(
                login.get("Email"),
                login.get("Password")
        );

        Assert.assertTrue(
                pages.loginPage().isLoggedIn(),
                "Login Failed!"
        );

        // Products
        pages.homePage().clickProducts();

        pages.productsPage().searchProduct(
                product.get("Product")
        );

        pages.productsPage().addFirstProductToCart();

        pages.productsPage().clickViewCart();

        Assert.assertTrue(
                pages.cartPage().isCartDisplayed(),
                "Cart not displayed!"
        );

        // Checkout
        pages.cartPage().clickProceedToCheckout();

        Assert.assertTrue(
                pages.checkoutPage().isCheckoutPageDisplayed(),
                "Checkout page not displayed!"
        );

        pages.checkoutPage().enterComment(
                "Please deliver carefully."
        );

        pages.checkoutPage().clickPlaceOrder();

        Assert.assertTrue(
                page.url().contains("payment"),
                "Payment page not opened!"
        );
    }
}