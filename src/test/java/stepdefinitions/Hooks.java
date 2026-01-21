package stepdefinitions;

import com.microsoft.playwright.Page;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.PlaywrightDriver;

import java.nio.file.Paths;

public class Hooks {

    public Page page;

    @Before
    public void setup() {
        PlaywrightDriver.setupDriver();
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            page = PlaywrightDriver.getPage();
            byte[] screenshot = page.screenshot(new Page.ScreenshotOptions().setFullPage(true)
                    .setPath(Paths.get("./screenshots/screenshot.png"))
            );
            scenario.attach(screenshot, "image/png", "Failed Step Screenshot");
        }

        PlaywrightDriver.closeBrowser();
        PlaywrightDriver.quitPlaywright();
    }
}
