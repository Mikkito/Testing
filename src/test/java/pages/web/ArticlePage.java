package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.WaitUtils;

public class ArticlePage {

    private WebDriver driver;

    private By heading = By.id("firstHeading");

    public ArticlePage(WebDriver driver) {
        this.driver = driver;
    }

    public String getTitle() {
    	WaitUtils.waitForVisible(driver, heading);
        return driver.findElement(heading).getText();
    }
}