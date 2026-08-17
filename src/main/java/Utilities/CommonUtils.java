package Utilities;

import com.microsoft.playwright.Page;

public class CommonUtils {

    public static void waitForPageLoad(Page page) {
        page.waitForLoadState();
    }

    public static void scrollToBottom(Page page) {
        page.evaluate("window.scrollTo(0, document.body.scrollHeight)");
    }

    public static void scrollToTop(Page page) {
        page.evaluate("window.scrollTo(0, 0)");
    }

    public static void waitForMilliseconds(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}