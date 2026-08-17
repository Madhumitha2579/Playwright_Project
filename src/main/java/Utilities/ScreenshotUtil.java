package Utilities;

import Base.PlaywrightFactory;
import com.microsoft.playwright.Page;

import java.nio.file.Paths;

public class ScreenshotUtil {

    public static String captureScreenshot(String testName) {

        Page page = PlaywrightFactory.getPage();

        String path = "screenshots/" + testName + ".png";

        page.screenshot(
                new Page.ScreenshotOptions()
                        .setPath(Paths.get(path))
                        .setFullPage(true)
        );

        return path;
    }
}