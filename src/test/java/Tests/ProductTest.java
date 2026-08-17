package Tests;

import Base.BaseTest;
import Constants.FilePaths;
import Utilities.ExcelReader;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

public class ProductTest extends BaseTest {

    @Test
    public void searchAndAddProductTest() {

        Map<String, String> data = ExcelReader.getRowData(
                FilePaths.PRODUCT_DATA,
                "Sheet1",
                1
        );

        pages.homePage().clickProducts();

        pages.productsPage().searchProduct(
                data.get("Product")
        );

        Assert.assertTrue(
                pages.productsPage().isSearchResultDisplayed(),
                "Search Result Not Displayed!"
        );

        pages.productsPage().addFirstProductToCart();

        pages.productsPage().clickViewCart();

        Assert.assertTrue(
                //false,
                pages.cartPage().isCartDisplayed(),
                "Product was not added to Cart!"
        );
    }
}