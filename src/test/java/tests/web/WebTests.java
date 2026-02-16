package tests.web;

import base.BaseTest;
import pages.web.ArticlePage;
import pages.web.MainPage;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WebTests extends BaseTest {

    @Test
    public void searchTest() {
        MainPage main = new MainPage(driver);
        main.search("Selenium");

        ArticlePage article = new ArticlePage(driver);
        Assert.assertTrue(article.getTitle().contains("Selenium"));
    }

    @Test
    public void titleTest() {
        Assert.assertTrue(driver.getTitle().contains("Wikipedia"));
    }

    @Test
    public void languageSwitchTest() {
        driver.findElement(By.id("js-link-box-ru")).click();
        Assert.assertTrue(driver.getCurrentUrl().contains("ru.wikipedia"));
    }

    @Test
    public void logoVisibleTest() {
        Assert.assertTrue(
            driver.findElement(By.className("central-featured-logo")).isDisplayed()
        );
    }
}