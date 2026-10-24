package api.cucumber.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginActionStepDefScenarioWithExample {
    private WebDriver driver;
    @Given("User is on the HomePage")
    public void user_is_on_the_home_page() {
        WebDriverManager.chromedriver().setup();
        driver=new ChromeDriver();

    }
    @When("User Navigates to Login Page")
    public void user_navigates_to_login_page() {
        System.out.println("User Navigates to Login Page");
    }
    @When("User enters {string} and {string}")
    public void user_enters_and(String string, String string2) {
        System.out.println("User enters username and password");
        System.out.println("Username is updated to: "+string+" password is "+string2);
    }
    @Then("Message displayed Login Successful")
    public void message_displayed_login_successful() {
        System.out.println("Message displayed Login Successful");
    }

}
