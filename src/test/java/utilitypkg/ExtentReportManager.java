package utilitypkg;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager {
    public static ExtentReports getReportInstance() {


        ExtentSparkReporter reporter =
                new ExtentSparkReporter("./Reports/NykaaReport.html");

        reporter.config().setDocumentTitle("Nykaa Automation Report");
        reporter.config().setReportName("Functional Testing");
        reporter.config().setTheme(Theme.DARK);

        ExtentReports extent = new ExtentReports();

        extent.attachReporter(reporter);

        extent.setSystemInfo("Host Name", "Local Host");
        extent.setSystemInfo("OS", "Windows 11");
        extent.setSystemInfo("Tester", "Aswini");
        extent.setSystemInfo("Browser", "Chrome");

        return extent;
    }
}
