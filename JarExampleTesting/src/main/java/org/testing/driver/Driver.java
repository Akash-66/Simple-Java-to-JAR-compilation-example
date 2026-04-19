package org.testing.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testing.configuration.Configurations;

import java.io.File;
import java.nio.file.Paths;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Driver {
    private static WebDriver driver;

    public static WebDriver openBrowser()
    {
        Configurations configurations = new Configurations();
        String browser = configurations.getBrowserType();
        if(browser.equalsIgnoreCase("chrome")) {
            String driverPath = Paths.get(System.getProperty("user.dir"), "Drivers", "chromedriver.exe").toString();
            File driverFile = new File(driverPath);
            if (!driverFile.exists()) {
                driverPath = Paths.get(System.getProperty("user.dir"), "src", "main", "resources", "Drivers", "chromedriver.exe").toString();
            }
            System.setProperty("webdriver.chrome.driver", driverPath);
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--remote-allow-origins=*");
            Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            return driver;
        }
        else
        {
            return null;
        }
    }
}
