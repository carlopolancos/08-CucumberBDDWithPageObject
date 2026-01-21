package stepdefinitions;

import base.BasePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.HomePage;
import pages.NewCarsPage;
import utils.PlaywrightDriver;

public class CarWaleSteps {

    HomePage homePage = new HomePage();
    NewCarsPage newCarsPage = new NewCarsPage();

    @Given("user navigates to carwale website")
    public void user_navigates_to_carwale_website() {
        PlaywrightDriver.openPage(PlaywrightDriver.config.getProperty("testsiteurl"));
    }

    @When("user mouseover to new cars")
    public void user_mouseover_to_new_cars() {
        homePage.mouseOverNewCars();
//        try {
//            Thread.sleep(2000);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
    }

    @Then("user clicks on Findnewcars link")
    public void user_clicks_on_findnewcars_link() {
        homePage.clickFindNewCars();
    }

    @Then("user clicks on {string} car")
    public void user_clicks_on_car(String carBrand) {
        switch(carBrand){
            case "Toyota" -> newCarsPage.gotoToyota();
            case "Kia" -> newCarsPage.gotoKia();
            case "Honda" -> newCarsPage.gotoHonda();
            case "BMW" -> newCarsPage.gotoBMW();
        };
//        try {
//            Thread.sleep(1000);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
    }

    @Then("user validates carTitle as {string}")
    public void user_validates_car_title_as(String carTitle) {
//        System.out.println("Car Title from page: " + BasePage.carBase.getCarTitle());
//        System.out.println("Expected Car Title: " + carTitle);
        Assert.assertEquals(BasePage.carBase.getCarTitle(), carTitle);
    }

    @Then("user find the car name and prices")
    public void user_find_the_car_name_and_prices() {
        BasePage.carBase.getCarNameAndPrice();
    }
}
