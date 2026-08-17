package Utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {

        if (extent == null) {

            String timestamp = new SimpleDateFormat(
                    "yyyy-MM-dd_HH-mm-ss"
            ).format(new Date());

            String reportPath =
                    "reports/ExtentReport_" + timestamp + ".html";

            ExtentSparkReporter sparkReporter =
                    new ExtentSparkReporter(reportPath);

            sparkReporter.config().setDocumentTitle(
                    "Playwright Automation Report"
            );

            sparkReporter.config().setReportName(
                    "Automation Test Execution"
            );

            extent = new ExtentReports();

            extent.attachReporter(sparkReporter);

            extent.setSystemInfo(
                    "Framework",
                    "Playwright + Java"
            );

            extent.setSystemInfo(
                    "TestNG",
                    "TestNG"
            );

            extent.setSystemInfo(
                    "Browser",
                    "Configured Browser"
            );
        }

        return extent;
    }
}