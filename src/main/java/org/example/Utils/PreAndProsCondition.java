package org.example.Utils;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;
import io.cucumber.java.Scenario;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static net.thucydides.core.webdriver.ThucydidesWebDriverSupport.getDriver;

public class PreAndProsCondition {
    private static final Logger LOGGER = LoggerFactory.getLogger(PreAndProsCondition.class);
    public static String screenShot = Parameters.RutaEvidencia;

    @Before(order = 2)
    public void beforeScenario(Scenario scenario) {
        LOGGER.info("_____________________________________________________");
        LOGGER.info("Running: " + scenario.getName());
        String nombreCarpeta = scenario.getName().replaceAll("[\\\\/:*?\"<>|]", "_");
        screenShot = Parameters.RutaEvidencia + ScreenShot.getCurrentDateTime() + "_" + nombreCarpeta;
        Parameters.RutaEvidenciaActual = screenShot;
        ScreenShot.createFolder(screenShot);
    }

    @After
    public void afterScenario(Scenario scenario) {
        LOGGER.info("Finishing: " + scenario.getName());
        try {
            WebDriver driver = getDriver();
            if (driver != null && driver.getCurrentUrl().startsWith("http")) {
                JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
                jsExecutor.executeScript("window.localStorage.clear();");
                jsExecutor.executeScript("window.sessionStorage.clear();");
            }
        } catch (Exception ignored) {
        }
        screenShot = Parameters.RutaEvidencia;
    }

    @BeforeStep
    public void beforeStep(Scenario scenario) {
        LOGGER.info("Step: " + scenario.getName());
    }
}
