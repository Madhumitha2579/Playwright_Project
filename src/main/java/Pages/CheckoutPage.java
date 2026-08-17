package Pages;

import com.microsoft.playwright.Page;

public class CheckoutPage extends BasePage {

    private final String placeOrderButton = "a[href='/payment']";
    private final String commentBox = "textarea[name='message']";

    public CheckoutPage(Page page) {
        super(page);
    }

    public boolean isCheckoutPageDisplayed() {
        return page.url().contains("checkout");
    }

    public void enterComment(String comment) {
        fill(commentBox, comment);
    }

    public void clickPlaceOrder() {
        click(placeOrderButton);
    }
}