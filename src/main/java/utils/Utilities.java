package utils;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class Utilities {

    public static final int IMPLICIT_WAIT_TIME = 15;
    public static final int PAGE_LOAD_TIME = 30;

    public static String generateEmailWithTimeStamp() {
        Date date = new Date();
        String timestamp = date.toString().replace(" ", "_").replace(":", "_");
        return "user" + timestamp + "@gmail.com";
    }

    public static String captureScreenshot(WebDriver driver, String testName) {
        String folderPath = System.getProperty("user.dir") + File.separator + "Screenshots";
        File folder = new File(folderPath);
        if (!folder.exists()) folder.mkdirs();

        String destinationPath = folderPath + File.separator + testName + ".png";
        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        try {
            FileHandler.copy(srcFile, new File(destinationPath));
            System.out.println("Screenshot captured at: " + destinationPath);
        } catch (IOException e) {
            e.printStackTrace();
        }

        return destinationPath;
    }

}
