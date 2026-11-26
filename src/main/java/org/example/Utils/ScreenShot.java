package org.example.Utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenShot {

    public static String captureScreenshot(WebDriver driver, String folder) {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File targetDir = new File(getResourcePath(folder));
        if (!targetDir.exists()) {
            targetDir.mkdirs();
        }
        File targetFile = new File(targetDir, "evidencia_" + getCurrentDateTime() + ".png");

        try {
            FileHandler.copy(src, targetFile);
        } catch (IOException e) {
            System.out.println("Error al capturar pantalla: " + e.getMessage());
        }
        return targetFile.getAbsolutePath();
    }

    public static String captureScreenshot(WebDriver driver, String folder, String screenName) {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File targetDir = new File(getResourcePath(folder));
        if (!targetDir.exists()) {
            targetDir.mkdirs();
        }
        String fileName = "evidencia_" + getCurrentDateTime() + "_" + screenName + ".png";
        File targetFile = new File(targetDir, fileName);

        try {
            FileHandler.copy(src, targetFile);
        } catch (IOException e) {
            System.out.println("Error al capturar pantalla: " + e.getMessage());
        }
        return targetFile.getAbsolutePath();
    }

    public static String getCurrentDateTime() {
        DateFormat customFormat = new SimpleDateFormat("dd-MM-yyyy_HH-mm-ss");
        return customFormat.format(new Date());
    }

    public static String getResourcePath(String path) {
        String cleanPath = path.replaceFirst("^[/\\\\]+", "");
        return Paths.get(System.getProperty("user.dir"), cleanPath).toString();
    }

    public static void createFolder(String folderName) {
        File folder = new File(getResourcePath(folderName));
        if (!folder.exists()) {
            folder.mkdirs();
        }
    }
}
