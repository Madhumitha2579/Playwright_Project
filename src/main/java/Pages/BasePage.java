package Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
public class BasePage {

    protected Page page;

    public BasePage(Page page) {
        this.page = page;
    }

    protected void click(String locator) {

        closeAdIfPresent();

        page.locator(locator).click();
    }

    protected void fill(String locator, String value) {

        closeAdIfPresent();

        page.locator(locator).fill(value);
    }

    protected void type(String locator, String value) {
        page.locator(locator).type(value);
    }

    protected void selectByValue(String locator, String value) {
        page.locator(locator).selectOption(value);
    }

    protected void check(String locator) {
        page.check(locator);
    }

    protected void hover(String locator) {
        page.hover(locator);
    }

    protected boolean isVisible(String locator) {
        return page.locator(locator).isVisible();
    }

    protected String getText(String locator) {
        return page.locator(locator).textContent();
    }

    protected void navigate(String url) {
        page.navigate(url);
    }

    protected String getTitle() {
        return page.title();
    }

    protected Locator locator(String locator) {
        return page.locator(locator);
    }
    public void closeAdIfPresent() {

        try {
            Locator closeButton = page.getByText("Close", new Page.GetByTextOptions().setExact(true));

            if (closeButton.isVisible()) {
                closeButton.click(
                        new Locator.ClickOptions().setTimeout(2000)
                );
            }

        } catch (Exception e) {
            // Ad is not present, continue normally
        }
    }
    public void waitForLoad() {
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
    }
    protected void waitForSeconds(int seconds) {

        page.waitForTimeout(seconds * 1000L);

    }
}