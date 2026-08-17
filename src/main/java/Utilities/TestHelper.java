package Utilities;

import Pages.PageManager;

public class TestHelper {

    private final PageManager pages;

    public TestHelper(PageManager pages) {
        this.pages = pages;
    }

    // Login
    public void login(String email, String password) {

        pages.homePage().clickSignupLogin();

        pages.loginPage().login(email, password);
    }

    // Search Product
    public void searchProduct(String productName) {

        pages.homePage().clickProducts();

        pages.productsPage().searchProduct(productName);
    }

    // Add Product
    public void addProductToCart() {

        pages.productsPage().addFirstProductToCart();
    }

    // View Cart
    public void viewCart() {

        pages.productsPage().clickViewCart();
    }

    // Proceed To Checkout
    public void proceedToCheckout() {

        pages.cartPage().clickProceedToCheckout();
    }

    // Place Order
    public void placeOrder(String comment) {

        pages.checkoutPage().enterComment(comment);

        pages.checkoutPage().clickPlaceOrder();
    }
}