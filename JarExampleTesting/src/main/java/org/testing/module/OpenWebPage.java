package org.testing.module;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testing.click.ClickButton;
import org.testing.configuration.Configurations;
import org.testing.driver.Driver;

import java.time.Duration;

public class OpenWebPage {
    private static WebDriver driver = Driver.openBrowser();

    public static void openWebPageAndLogin()
    {

        Configurations configurations = new Configurations();
        String urlValue = configurations.getUrlValue();
        int waitValue = configurations.getTimeout();
        String user = configurations.getUserName();
        String pass = configurations.getPasswordValue();

        driver.get(urlValue);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(waitValue));
        WebElement userField = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("username")));
        userField.sendKeys(user);
        WebElement passwordField = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("password")));
        passwordField.sendKeys(pass);
        WebElement submitButton = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("submit")));
        ClickButton.clickButton(driver,submitButton);
        WebElement afterLoginMessage = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='post-content']/p/strong")));
        System.out.println(afterLoginMessage.getText()+" and current page title is "+driver.getTitle());
        WebElement logOutButton = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='wp-block-button aligncenter is-style-fill']/a")));
        ClickButton.clickButton(driver,logOutButton);
        System.out.println("Congratulations student. You successfully logged out! and current page title is "+driver.getTitle());
        driver.quit();
    }
}
