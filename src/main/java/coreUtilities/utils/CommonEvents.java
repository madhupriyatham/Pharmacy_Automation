package coreUtilities.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class CommonEvents {
    WebDriver driver;
    public CommonEvents(WebDriver d) { this.driver = d; }

    // ===== Basic element actions =====
    public WebElement findElement(By loc) {
        return driver.findElement(loc);
    }

    public void click(By loc) {
        driver.findElement(loc).click();
    }

    public void click(WebElement el) {
        el.click();
    }

    public void clear(By loc) {
        driver.findElement(loc).clear();
    }

    public void clear(WebElement el) {
        el.clear();
    }

    public void sendKeys(By loc, CharSequence... val) {
        driver.findElement(loc).sendKeys(val);
    }

    public void sendKeys(WebElement el, CharSequence... val) {
        el.sendKeys(val);
    }

    // ===== Getters =====
    public String getTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getAttribute(By loc, String attr) {
        return driver.findElement(loc).getAttribute(attr);
    }

    // ===== List of elements =====
    public List<WebElement> getWebElements(By loc) {
        return driver.findElements(loc);
    }

    // ===== Display checks =====
    public boolean isDisplayed(By loc) {
        try { return driver.findElement(loc).isDisplayed(); }
        catch (Exception e) { return false; }
    }

    public boolean isDisplayed(WebElement el) {
        try { return el.isDisplayed(); }
        catch (Exception e) { return false; }
    }

    // ===== Waits =====
    public boolean waitForUrlContains(String part, int sec) {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(sec))
                    .until(ExpectedConditions.urlContains(part));
        } catch (Exception e) {
            return false;
        }
    }

	public void navigateTo(String url) {
		// TODO Auto-generated method stub
		driver.get(url);
		
	}
}
