package Pages;

import com.microsoft.playwright.Page;

public class PageManager {

    private final Page page;

    private HomePage homePage;
    private LoginPage loginPage;
    private SignupPage signupPage;
    private ProductsPage productsPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;
    private PaymentPage paymentPage;

    public PageManager(Page page) {
        this.page = page;
    }

    public HomePage homePage() {
        if (homePage == null) {
            homePage = new HomePage(page);
        }
        return homePage;
    }

    public LoginPage loginPage() {
        if (loginPage == null) {
            loginPage = new LoginPage(page);
        }
        return loginPage;
    }

    public SignupPage signupPage() {
        if (signupPage == null) {
            signupPage = new SignupPage(page);
        }
        return signupPage;
    }

    public ProductsPage productsPage() {
        if (productsPage == null) {
            productsPage = new ProductsPage(page);
        }
        return productsPage;
    }

    public CartPage cartPage() {
        if (cartPage == null) {
            cartPage = new CartPage(page);
        }
        return cartPage;
    }

    public CheckoutPage checkoutPage() {
        if (checkoutPage == null) {
            checkoutPage = new CheckoutPage(page);
        }
        return checkoutPage;
    }

    public PaymentPage paymentPage() {
        if (paymentPage == null) {
            paymentPage = new PaymentPage(page);
        }
        return paymentPage;
    }
}