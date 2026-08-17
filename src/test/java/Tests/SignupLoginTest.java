package Tests;

import Base.BaseTest;
import Constants.FilePaths;
import Utilities.DataGenerator;
import Utilities.ExcelReader;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

public class SignupLoginTest extends BaseTest {

    @Test(priority = 1)
    public void signupTest() {

        Map<String, String> data = ExcelReader.getRowData(
                FilePaths.SIGNUP_DATA,
                "Sheet1",
                1
        );

        String generatedEmail =
                DataGenerator.generateUniqueEmail(data.get("Name"));

        pages.homePage().clickSignupLogin();

        pages.signupPage().enterSignupDetails(
                data.get("Name"),
                generatedEmail
        );

        pages.signupPage().fillAccountInformation(
                data.get("Password"),
                data.get("Day"),
                data.get("Month"),
                data.get("Year")
        );

        pages.signupPage().fillAddressInformation(
                data.get("FirstName"),
                data.get("LastName"),
                data.get("Company"),
                data.get("Address"),
                data.get("Country"),
                data.get("State"),
                data.get("City"),
                data.get("Zipcode"),
                data.get("Mobile")
        );

        pages.signupPage().clickCreateAccount();

        Assert.assertTrue(
                pages.signupPage().isAccountCreated(),
                "Account Creation Failed!"
        );

        pages.signupPage().clickContinue();
    }

    @Test(priority = 2)
    public void loginTest() {

        Map<String, String> data = ExcelReader.getRowData(
                FilePaths.LOGIN_DATA,
                "Sheet1",
                1
        );

        pages.homePage().clickSignupLogin();

        pages.loginPage().login(
                data.get("Email"),
                data.get("Password")
        );

        Assert.assertTrue(
                pages.loginPage().isLoggedIn(),
                "Login Failed!"
        );

        pages.loginPage().logout();
    }
}