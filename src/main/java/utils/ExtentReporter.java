package utils;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReporter {

    public static ExtentReports generateExtentReport() {

        String reportFolderPath = System.getProperty("user.dir") + "\\test-output\\ExtentReports";
        File reportFolder = new File(reportFolderPath);
        if (!reportFolder.exists()) {
            reportFolder.mkdirs();
        }

        File reportFile = new File(reportFolderPath + "\\extentReport.html");
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportFile);

        sparkReporter.config().setTheme(Theme.DARK);
        sparkReporter.config().setReportName("Automation Results Report");
        sparkReporter.config().setDocumentTitle("TN Automation Report");
        sparkReporter.config().setTimeStampFormat("dd/MM/yyyy hh:mm:ss");

        ExtentReports extentReport = new ExtentReports();
        extentReport.attachReporter(sparkReporter);

        Properties configProp = new Properties();
        File configFile = new File(System.getProperty("user.dir") + "\\src\\main\\java\\config\\config.properties");

        try (FileInputStream fis = new FileInputStream(configFile)) {
            configProp.load(fis);
        } catch (Exception e) {
            e.printStackTrace();
        }

        extentReport.setSystemInfo("Application URL", configProp.getProperty("url", "N/A"));
        extentReport.setSystemInfo("Browser Name", configProp.getProperty("browserName", "N/A"));
        extentReport.setSystemInfo("Email", configProp.getProperty("validEmail", "N/A"));
        extentReport.setSystemInfo("Password", configProp.getProperty("validPassword", "N/A"));
        extentReport.setSystemInfo("OS", System.getProperty("os.name"));
        extentReport.setSystemInfo("Username", System.getProperty("user.name"));
        extentReport.setSystemInfo("Java Version", System.getProperty("java.version"));

        return extentReport;
    }
}
