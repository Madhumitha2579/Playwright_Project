package Pages;

import com.microsoft.playwright.Page;

public class HomePage extends BasePage {

    private final String signupLoginBtn = "a[href='/login']";
    private final String productsBtn = "a[href='/products']";
    private final String cartBtn = "a[href='/view_cart']";
    private final String homeLogo = "img[alt='Website for automation practice']";

    public HomePage(Page page) {
        super(page);
    }

    public void clickSignupLogin() {
        click(signupLoginBtn);
    }

    public void clickProducts() {
        click(productsBtn);
    }

    public void clickCart() {
        click(cartBtn);
    }

    public boolean isHomePageDisplayed() {
        return isVisible(homeLogo);
    }

    public String getHomePageTitle() {
        return getTitle();
    }
}