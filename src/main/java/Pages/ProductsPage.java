package Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class ProductsPage extends BasePage {

    private final String searchBox = "#search_product";
    private final String searchButton = "#submit_search";
    private final String searchedProducts = ".features_items";
    private final String firstProduct = ".features_items .product-image-wrapper";

    private final String addFirstProduct =
            ".features_items .product-image-wrapper a[data-product-id='1']";

    private final String continueShopping = "button.btn-success";
    private final String viewCart = "u";

    public ProductsPage(Page page) {
        super(page);
    }

    public void searchProduct(String productName) {

        fill(searchBox, productName);
        click(searchButton);
    }

    public boolean isSearchResultDisplayed() {

        return isVisible(searchedProducts);
    }

    public void addFirstProductToCart() {

        Locator product = page.locator(firstProduct).first();

        product.hover();

        page.locator(addFirstProduct)
                .first()
                .click();
    }

    public void clickContinueShopping() {

        click(continueShopping);
    }

    public void clickViewCart() {

        click(viewCart);
    }
}