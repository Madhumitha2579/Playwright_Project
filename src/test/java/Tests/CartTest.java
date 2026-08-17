package Tests;

import Base.BaseTest;
import Constants.FilePaths;
import Utilities.ExcelReader;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

public class CartTest extends BaseTest {

    @Test
    public void verifyCartAndRemoveProductTest() {

        Map<String, String> data = ExcelReader.getRowData(
                FilePaths.PRODUCT_DATA,
                "Sheet1",
                1
        );

        pages.homePage().clickProducts();

        pages.productsPage().searchProduct(
                data.get("Product")
        );

        pages.productsPage().addFirstProductToCart();

        pages.productsPage().clickViewCart();

        Assert.assertTrue(
                pages.cartPage().isCartDisplayed(),
                "Cart is not displayed!"
        );

        pages.cartPage().removeProduct();

        Assert.assertTrue(
                pages.cartPage().isCartEmpty(),
                "Product was not removed from cart!"
        );
    }
}