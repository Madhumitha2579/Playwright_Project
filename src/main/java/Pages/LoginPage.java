package Pages;

import com.microsoft.playwright.Page;

public class LoginPage extends BasePage {

    private final String email = "input[data-qa='login-email']";
    private final String password = "input[data-qa='login-password']";
    private final String loginButton = "button[data-qa='login-button']";
    private final String loggedInUser = "a:has-text('Logged in as')";
    private final String logoutButton = "a[href='/logout']";

    public LoginPage(Page page) {
        super(page);
    }

    public void login(String userEmail, String userPassword) {

        fill(email, userEmail);
        fill(password, userPassword);
        click(loginButton);
    }

    public boolean isLoggedIn() {
        return isVisible(loggedInUser);
    }

    public void logout() {
        click(logoutButton);
    }
}