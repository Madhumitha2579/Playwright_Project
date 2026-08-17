package Pages;

import com.microsoft.playwright.Page;

public class PaymentPage extends BasePage {

    private final String nameOnCard = "input[name='name_on_card']";
    private final String cardNumber = "input[name='card_number']";
    private final String cvc = "input[name='cvc']";
    private final String expiryMonth = "input[name='expiry_month']";
    private final String expiryYear = "input[name='expiry_year']";

    private final String payButton = "#submit";

    private final String successMessage =
            "p:has-text('Congratulations! Your order has been confirmed!')";

    public PaymentPage(Page page) {
        super(page);
    }

    public void enterPaymentDetails(String name,
                                    String number,
                                    String cvcNumber,
                                    String month,
                                    String year) {

        fill(nameOnCard, name);
        fill(cardNumber, number);
        fill(cvc, cvcNumber);
        fill(expiryMonth, month);
        fill(expiryYear, year);
    }

    public void clickPayButton() {

        click(payButton);
    }

    public boolean isOrderPlaced() {

        waitForLoad();

        return isVisible(successMessage);
    }

}