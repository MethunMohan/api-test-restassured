package Steps;

import Tests.CategoriesAPI;
import Utills.DataUtills;
import cucumber.api.DataTable;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

import java.util.Map;

/**
 * Step Defenitions for the categories scenario are placed here.These are cucumber generated methods
 *
 * @author methunmohan
 */
public class CategoriesStepDefenition {

    CategoriesAPI categoriesTest = new CategoriesAPI();

    @Given("^a user sets up a request for category (\\d+)$")
    public void a_user_sets_up_a_request_for_category(int categoryId) throws Throwable {
       categoriesTest.setUpCategoriesRequestSpecification(categoryId);
    }

    @When("^a user hits categories endpoint$")
    public void a_user_hits_categories_endpoint() throws Throwable {
       categoriesTest.hitCategories();
    }

    @Then("^the response status code is (\\d+)$")
    public void the_response_status_code_is(int statusCode) throws Throwable {
        categoriesTest.validateCategoriesResponseCode(statusCode);
    }

    @Then("^response matches the following JSONPath in any order$")
    public void response_matches_the_following_JSONPath_in_any_order(DataTable dataTable) throws Throwable {
        Map<String,String> dataMap = DataUtills.convertToMap(dataTable);
        categoriesTest.validateResponseMatchesJSONPath(dataMap);
    }

    @Then("^element \"([^\"]*)\" with object \"([^\"]*)\" contains text \"([^\"]*)\"$")
    public void element_with_object_contains_text(String element, String object1, String object2) throws Throwable {
      categoriesTest.validatePromotionsElement(element,object1,object2);
    }
}
