package base;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;
import org.testng.Assert;
import utils.PlaywrightDriver;

public class BasePage {

    public static Page page;
    public static CarBase carBase;

    public BasePage () {
        page = PlaywrightDriver.getPage();
        carBase = new CarBase(page);
    }

    public void click(String locatorKey) {
        String selector = PlaywrightDriver.OR.getProperty(locatorKey);
        try {
            page.locator(selector).click();
        } catch (Throwable t) {
            Assert.fail(t.getMessage());
        }
    }

    public void hover(String locatorKey) {
        String selector = PlaywrightDriver.OR.getProperty(locatorKey);
        try {
            page.locator(selector).hover(new Locator.HoverOptions().setTimeout(30000));
        } catch (Throwable t) {
            Assert.fail(t.getMessage());
        }
    }

    public void fill(String locatorKey, String value) {
        String selector = PlaywrightDriver.OR.getProperty(locatorKey);
        try {
            page.locator(selector).fill(value);
        } catch (Throwable t) {
            Assert.fail(t.getMessage());
        }
    }

    public void select(String locatorKey, String value) {
        String selector = PlaywrightDriver.OR.getProperty(locatorKey);
        try {
            page.locator(selector).selectOption(new SelectOption().setLabel(value));
        } catch (Throwable t) {
            Assert.fail(t.getMessage());
        }
    }

    public boolean isElementPresent(String locatorKey) {
        String selector = PlaywrightDriver.OR.getProperty(locatorKey);
        Locator element = page.locator(selector);
        try {
            page.waitForSelector(selector, new Page.WaitForSelectorOptions().setTimeout(5000));
            if (element.isVisible()) {
                return true;
            } else {
                return false;
            }
        } catch (Throwable t) {
            return false;
        }
    }

}
