package restAssured;

import com.jayway.jsonpath.Configuration;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import org.hamcrest.Matchers;

import static org.hamcrest.MatcherAssert.assertThat;
import static com.jayway.jsonpath.matchers.JsonPathMatchers.hasJsonPath;

import java.util.Map;

/**
 * Contains generic methods to validate the response i.e. response code,JSON Path Equals,Regex Matcher,Validate Header,Validate Cookie
 * Please Note: Only methods required for assignment are present here
 *
 * @author methunmohan
 */
public class ResponseValidation {

    /**
     * This method is used to validate if the actual response code is the expected one or not.
     * Please Note: Logging is done here so that we can see the actual response in the console during execution
     * @param response response for which status code has to be validated
     * @param statusCode expected status code
     * @return
     */
    public static ValidatableResponse validateResponseCode(Response response, int statusCode) {
        return response.then().log().all().assertThat().statusCode(statusCode);
    }

    /**
     * This method is used to validate if the response body contains the key value mappings we expect,
     * Hamcrest Matchers are used here.
     * @param dataMap
     */
    /**
     * This method is used to validate if the response body contains the key value mappings we expect,
     * Hamcrest Matchers are used here.
     * @param response response which has to be checked
     * @param dataMap key value pair of Json Path and expected value
     */
    public static void validateJSONResponseEqualsExpected(Response response,Map<String, String> dataMap) {
        Object json = Configuration.defaultConfiguration().jsonProvider().parse(response.asString());
        for (String key : dataMap.keySet()) {
            String value = dataMap.get(key);
            assertThat(json, hasJsonPath(key, Matchers.hasToString(value)));
        }
    }
}
