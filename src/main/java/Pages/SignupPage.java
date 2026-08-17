package Pages;

import com.microsoft.playwright.Page;

public class SignupPage extends BasePage {

    private final String name = "input[data-qa='signup-name']";
    private final String email = "input[data-qa='signup-email']";
    private final String signupButton = "button[data-qa='signup-button']";

    private final String mrRadio = "#id_gender1";
    private final String password = "#password";
    private final String day = "#days";
    private final String month = "#months";
    private final String year = "#years";

    private final String firstName = "#first_name";
    private final String lastName = "#last_name";
    private final String company = "#company";
    private final String address = "#address1";
    private final String country = "#country";
    private final String state = "#state";
    private final String city = "#city";
    private final String zipcode = "#zipcode";
    private final String mobile = "#mobile_number";

    private final String createAccount = "button[data-qa='create-account']";
    private final String accountCreated = "h2[data-qa='account-created']";
    private final String continueButton = "a[data-qa='continue-button']";

    public SignupPage(Page page) {
        super(page);
    }

    public void enterSignupDetails(String userName, String userEmail) {

        fill(name, userName);
        fill(email, userEmail);
        click(signupButton);
    }

    public void fillAccountInformation(String passwordValue,
                                       String dayValue,
                                       String monthValue,
                                       String yearValue) {

        check(mrRadio);

        fill(password, passwordValue);

        page.locator(day).selectOption(dayValue);
        page.locator(month).selectOption(monthValue);
        page.locator(year).selectOption(yearValue);
    }

    public void fillAddressInformation(
            String firstName,
            String lastName,
            String company,
            String address,
            String country,
            String state,
            String city,
            String zipcode,
            String mobile) {

        fill(this.firstName, firstName);
        fill(this.lastName, lastName);
        fill(this.company, company);
        fill(this.address, address);

        selectByValue(this.country, country);

        fill(this.state, state);
        fill(this.city, city);
        fill(this.zipcode, zipcode);
        fill(this.mobile, mobile);
    }

    public void clickCreateAccount() {
        click(createAccount);
    }

    public boolean isAccountCreated() {
        return isVisible(accountCreated);
    }

    public void clickContinue() {
        click(continueButton);
    }
}