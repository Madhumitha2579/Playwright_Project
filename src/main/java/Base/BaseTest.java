package Base;

import Utilities.ConfigReader;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Tracing;
import org.testng.annotations.*;

import Pages.PageManager;
import Utilities.TestHelper;
import Listeners.TestListener;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitUntilState;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Listeners(TestListener.class)
public class BaseTest {

    protected Page page;
    protected PageManager pages;
    protected TestHelper helper;

    protected String browserName;


    @BeforeMethod
    @Parameters("browser")
    public void setUp(
            @Optional("chromium") String browser
    ) {

        browserName = browser;

        System.out.println(
                "======================================"
        );

        System.out.println(
                "BROWSER : " + browserName
        );

        System.out.println(
                "THREAD  : "
                        + Thread.currentThread().getId()
        );

        System.out.println(
                "======================================"
        );


        page = PlaywrightFactory.initializeBrowser(
                browserName
        );

        pages = new PageManager(page);

        helper = new TestHelper(pages);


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


        page.navigate(
                ConfigReader.getBaseUrl(),
                new Page.NavigateOptions()
                        .setWaitUntil(WaitUntilState.DOMCONTENTLOADED)
                        .setTimeout(60000)
        );
    }


    @AfterMethod
    public void tearDown() {

        try {

            if (
                    ConfigReader.isTraceEnabled()
                            &&
                            PlaywrightFactory.getContext() != null
            ) {

                String testName =
                        Thread.currentThread().getName()
                                .replaceAll("[^a-zA-Z0-9_-]", "_");

                Path traceDirectory =
                        Paths.get("traces");

                Files.createDirectories(
                        traceDirectory
                );


                Path tracePath =
                        traceDirectory.resolve(
                                browserName
                                        + "_"
                                        + testName
                                        + ".zip"
                        );


                PlaywrightFactory
                        .getContext()
                        .tracing()
                        .stop(
                                new Tracing.StopOptions()
                                        .setPath(tracePath)
                        );
            }

        } catch (Exception e) {

            System.out.println(
                    "Trace stop warning: "
                            + e.getMessage()
            );

        } finally {

            PlaywrightFactory.closeBrowser();
        }
    }
}