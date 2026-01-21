package pages;

import base.BasePage;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class NewCarsPage extends BasePage {


    public void gotoHonda(){
        click("honda_XPATH");
    }

    public void gotoToyota(){
        click("toyota_XPATH");
    }

    public void gotoKia(){
        click("kia_XPATH");
    }

    public void gotoBMW(){
        click("bmw_XPATH");
    }
}
