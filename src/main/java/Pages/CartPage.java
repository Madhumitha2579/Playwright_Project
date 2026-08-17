package Pages;

import com.microsoft.playwright.Page;

public class CartPage extends BasePage {

    private final String cartTable = "#cart_info_table";
    private final String proceedToCheckout = ".check_out";
    private final String removeProduct = ".cart_quantity_delete";

    // After removing the product, this text appears
    private final String emptyCartText = "#empty_cart";

    public CartPage(Page page) {
        super(page);
    }

    public boolean isCartDisplayed() {

        waitForLoad();

        return isVisible(cartTable);
    }

    public void clickProceedToCheckout() {

        click(proceedToCheckout);
    }

    public void removeProduct() {

        click(removeProduct);

        waitForSeconds(2);
    }

    public boolean isCartEmpty() {

        return page.locator("body").textContent()
                .contains("Cart is empty");
    }
}