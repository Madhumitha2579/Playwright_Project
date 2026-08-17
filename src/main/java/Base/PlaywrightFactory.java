package Base;

import Utilities.ConfigReader;
import com.microsoft.playwright.*;

import java.nio.file.Paths;

public class PlaywrightFactory {

    private static final ThreadLocal<Playwright> playwright =
            new ThreadLocal<>();

    private static final ThreadLocal<Browser> browser =
            new ThreadLocal<>();

    private static final ThreadLocal<BrowserContext> context =
            new ThreadLocal<>();

    private static final ThreadLocal<Page> page =
            new ThreadLocal<>();


    public static Page initializeBrowser(String browserName) {

        Playwright pw = Playwright.create();
        playwright.set(pw);

        BrowserType browserType;

        switch (browserName.toLowerCase()) {

            case "firefox":
                browserType = pw.firefox();
                break;

            case "webkit":
                browserType = pw.webkit();
                break;

            case "chromium":
            default:
                browserType = pw.chromium();
                break;
        }

        Browser br = browserType.launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(ConfigReader.isHeadless())
                        .setSlowMo(ConfigReader.getSlowMo())
        );

        browser.set(br);


        Browser.NewContextOptions options =
                new Browser.NewContextOptions();

        if (ConfigReader.isVideoEnabled()) {

            options.setRecordVideoDir(
                    Paths.get(
                            "videos",
                            browserName
                    )
            );
        }


        BrowserContext ctx = br.newContext(options);

        context.set(ctx);


        Page pg = ctx.newPage();

        pg.setDefaultTimeout(
                ConfigReader.getTimeout()
        );

        page.set(pg);

        return pg;
    }


    public static Playwright getPlaywright() {
        return playwright.get();
    }


    public static Browser getBrowser() {
        return browser.get();
    }


    public static BrowserContext getContext() {
        return context.get();
    }


    public static Page getPage() {
        return page.get();
    }


    public static void closeBrowser() {

        try {

            BrowserContext ctx = context.get();

            if (ctx != null) {
                ctx.close();
            }

        } catch (Exception e) {

            System.out.println(
                    "Context close warning: "
                            + e.getMessage()
            );

        }


        try {

            Browser br = browser.get();

            if (br != null) {
                br.close();
            }

        } catch (Exception e) {

            System.out.println(
                    "Browser close warning: "
                            + e.getMessage()
            );

        }


        try {

            Playwright pw = playwright.get();

            if (pw != null) {
                pw.close();
            }

        } catch (Exception e) {

            System.out.println(
                    "Playwright close warning: "
                            + e.getMessage()
            );

        }


        page.remove();
        context.remove();
        browser.remove();
        playwright.remove();
    }
}