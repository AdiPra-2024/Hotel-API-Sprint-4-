package base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentManager {
    private static ExtentReports extent;

    public synchronized static ExtentReports getInstance() {
        if (extent == null) {
            // Create report directory if not exists
            String reportDir = "target/ExtentReports";
            new File(reportDir).mkdirs();

            // Add timestamp to avoid overwriting old reports
            String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String filePath = reportDir + File.separator + "HotelApiTestReport_" + timeStamp + ".html";

            // Use ExtentSparkReporter instead of deprecated ExtentHtmlReporter
            ExtentSparkReporter spark = new ExtentSparkReporter(filePath);
            spark.config().setDocumentTitle("Hotel API Automation Report");
            spark.config().setReportName("Hotel API Test Results");
            spark.config().setTheme(Theme.STANDARD);

            extent = new ExtentReports();
            extent.attachReporter(spark);

            // Add system info
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Tester", "Aditya Prasad");
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
            extent.setSystemInfo("OS", System.getProperty("os.name"));
        }
        return extent;
    }
}