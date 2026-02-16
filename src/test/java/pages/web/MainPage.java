package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.WaitUtils;

public class MainPage {

    private WebDriver driver;

    private By searchInput = By.id("searchInput");
    private By searchButton = By.cssSelector("button[type='submit']");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    public void search(String text) {
    	WaitUtils.waitForVisible(driver, searchInput);
        driver.findElement(searchInput).sendKeys(text);
        driver.findElement(searchButton).click();
    }
}