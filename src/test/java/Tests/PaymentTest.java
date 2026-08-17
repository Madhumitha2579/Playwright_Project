package Tests;

import Base.BaseTest;
import Constants.FilePaths;
import Utilities.ExcelReader;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

public class PaymentTest extends BaseTest {

    @Test
    public void paymentTest() {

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
        pages.homePage().clickSignupLogin();

        pages.loginPage().login(
                login.get("Email"),
                login.get("Password")
        );

        Assert.assertTrue(
                pages.loginPage().isLoggedIn(),
                "Login Failed!"
        );

        // Product
        pages.homePage().clickProducts();

        pages.productsPage().searchProduct(
                product.get("Product")
        );

        pages.productsPage().addFirstProductToCart();

        pages.productsPage().clickViewCart();

        // Checkout
        pages.cartPage().clickProceedToCheckout();

        pages.checkoutPage().enterComment(
                "Please deliver carefully."
        );

        pages.checkoutPage().clickPlaceOrder();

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
                "Payment Failed!"
        );

    }

}