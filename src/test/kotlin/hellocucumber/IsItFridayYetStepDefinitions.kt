package hellocucumber

import io.cucumber.java.en.Given
import io.cucumber.java.en.Then
import io.cucumber.java.en.When
import org.assertj.core.api.Assertions.assertThat

class IsItFridayYetStepDefinitions {
    private lateinit var today: String
    private lateinit var actualAnswer: String

    @Given("today is {string}")
    fun today_is(today: String) {
        this.today = today
    }

    @When("I ask whether it's Friday yet")
    fun i_ask_whether_it_s_Friday_yet() {
        actualAnswer = if (today == "Friday") "TGIF" else "Nope"
    }

    @Then("I should be told {string}")
    fun i_should_be_told(expectedAnswer: String) {
        assertThat(actualAnswer).isEqualTo(expectedAnswer)
    }
}