package Base;

import Pages.PageManager;
import Utilities.ConfigReader;
import Utilities.TestHelper;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Tracing;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import Listeners.TestListener;

import java.nio.file.Paths;

@Listeners(TestListener.class)
public class BaseTest {

    protected Page page;
    protected PageManager pages;
    protected TestHelper helper;

    @BeforeMethod
    public void setUp() {

        System.out.println("========================================");
        System.out.println("BROWSER : chromium");
        System.out.println(
                "THREAD  : " +
                        Thread.currentThread().getId()
        );
        System.out.println("========================================");

        // Initialize Chromium browser
        page = PlaywrightFactory.initializeBrowser();

        // Initialize Page Manager
        pages = new PageManager(page);

        // Initialize Test Helper
        helper = new TestHelper(pages);

        // Start Playwright tracing if enabled
        if (ConfigReader.isTraceEnabled()) {

            PlaywrightFactory
                    .getContext()
                    .tracing()
                    .start(
                            new Tracing.StartOptions()
                                    .setScreenshots(true)
                                    .setSnapshots(true)
                                    .setSources(true)
                    );
        }

        // Open application
        page.navigate(
                ConfigReader.getBaseUrl()
        );
    }


    @AfterMethod
    public void tearDown() {

        // Stop tracing
        if (ConfigReader.isTraceEnabled()) {

            PlaywrightFactory
                    .getContext()
                    .tracing()
                    .stop(
                            new Tracing.StopOptions()
                                    .setPath(
                                            Paths.get(
                                                    "traces/trace.zip"
                                            )
                                    )
                    );
        }

        // Close browser
        PlaywrightFactory.closeBrowser();
    }
}