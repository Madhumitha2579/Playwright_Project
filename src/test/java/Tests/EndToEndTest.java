package Tests;

import Base.BaseTest;
import Constants.FilePaths;
import Utilities.ExcelReader;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

public class EndToEndTest extends BaseTest {

    @Test
    public void completeOrderFlowTest() {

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

        Map<String, String> payment = ExcelReader.getRowData(
                FilePaths.PAYMENT_DATA,
                "Sheet1",
                1
        );

        // Login
        helper.login(
                login.get("Email"),
                login.get("Password")
        );

        Assert.assertTrue(
                pages.loginPage().isLoggedIn(),
                "Login Failed!"
        );

        // Search Product
        helper.searchProduct(
                product.get("Product")
        );

        Assert.assertTrue(
                pages.productsPage().isSearchResultDisplayed(),
                "Product Search Failed!"
        );

        // Add Product
        helper.addProductToCart();

        // View Cart
        helper.viewCart();

        // Verify Cart
        Assert.assertTrue(
                pages.cartPage().isCartDisplayed(),
                "Cart is not displayed!"
        );

        // Proceed To Checkout
        helper.proceedToCheckout();

        Assert.assertTrue(
                pages.checkoutPage().isCheckoutPageDisplayed(),
                "Checkout page is not displayed!"
        );

        // Place Order
        helper.placeOrder(
                "Please deliver carefully."
        );

        // Payment
        pages.paymentPage().enterPaymentDetails(
                payment.get("Name"),
                payment.get("CardNumber"),
                payment.get("CVC"),
                payment.get("ExpiryMonth"),
                payment.get("ExpiryYear")
        );

        pages.paymentPage().clickPayButton();

        Assert.assertTrue(
                pages.paymentPage().isOrderPlaced(),
                "Order was not placed successfully!"
        );

        // Logout
        pages.loginPage().logout();

        Assert.assertTrue(
                page.url().contains("login"),
                "Logout Failed!"
        );
    }
}