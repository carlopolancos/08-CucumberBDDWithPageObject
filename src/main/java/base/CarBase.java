package base;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import org.testng.Assert;
import utils.PlaywrightDriver;

public class CarBase {

    public Page page;

    public CarBase(Page page) {
        this.page = page;
    }

    public String getCarTitle() {
        String selector = PlaywrightDriver.OR.getProperty("carTitle_CSS");
        String carTitle = page.locator(selector).innerText();
        try{
            return carTitle;
        } catch (Throwable t){
            Assert.fail(t.getMessage());
            return null;
        }
    }

    public void getCarNameAndPrice() {
        Locator carNames = page.locator(PlaywrightDriver.OR.getProperty("carName_XPATH"));
        Locator carPrices = page.locator(PlaywrightDriver.OR.getProperty("carPrice_XPATH"));

        for (int i =0; i < carPrices.count(); i++) {
            System.out.println(carNames.nth(i).innerText() + " is priced at " + carPrices.nth(i).innerText());
        }
    }
}
