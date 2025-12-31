package api.cucumber.steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class PostSteps {
    @Given("^user should be logged in$")
    public void user_should_be_logged_in() {
        System.out.println("User logged in");
    }

    @And("^should be present on the wall$")
    public void should_be_present_on_the_wall() {
        System.out.println("On the wall");
    }

    @When("^the user types the text in the text box$")
    public void the_user_types_the_text_in_the_text_box() {
        System.out.println("User types text in textbox");
    }

    @And("^clicks on the Post button$")
    public void clicks_on_the_Post_button() {
        System.out.println("Clicks on the Post button");
    }

    @Then("^the message should get posted on the wall$")
    public void the_message_should_get_posted_on_the_wall() {
        System.out.println("Message posted on user wall");
    }


}
