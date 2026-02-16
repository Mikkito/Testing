package tests.mobile;

import base.MobileBaseTest;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MobileTests extends MobileBaseTest {

    @Test
    public void searchTest() {
        driver.findElement(By.id("org.wikipedia:id/search_container")).click();
        driver.findElement(By.id("org.wikipedia:id/search_src_text"))
                .sendKeys("Appium");

        Assert.assertTrue(
            driver.findElements(By.id("org.wikipedia:id/page_list_item_title")).size() > 0
        );
    }

    @Test
    public void openArticleTest() {
        driver.findElement(By.id("org.wikipedia:id/search_container")).click();
        driver.findElement(By.id("org.wikipedia:id/search_src_text"))
                .sendKeys("Java");

        driver.findElement(By.id("org.wikipedia:id/page_list_item_title")).click();

        String title = driver.findElement(By.id("org.wikipedia:id/view_page_title_text")).getText();

        Assert.assertTrue(title.contains("Java"));
    }

    @Test
    public void scrollTest() {

        driver.findElement(By.id("org.wikipedia:id/search_container")).click();
        driver.findElement(By.id("org.wikipedia:id/search_src_text"))
                .sendKeys("Selenium");

        driver.findElement(By.id("org.wikipedia:id/page_list_item_title")).click();

        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true)).scrollToEnd(5)"
        ));

        Assert.assertTrue(true);
    }
}