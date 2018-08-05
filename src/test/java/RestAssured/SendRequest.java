package RestAssured;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

/**
 * Contains generic methods to trigger HTTP Methods like GET,POST,PUT,DELETE
 * Please Note: As the given assignment required just GET only one method stays here
 *
 * @author methunmohan
 */
public class SendRequest {

    public static Response response;

    /**
     * This method is used to do a HTTP GET using a previously build Request Specification
     * and sets the Response variable with a response which can be later validated.
     * Please Note: Logging is done so that we can see in the console if proper request if being sent
     * @param requestSpecification
     */
    public static void HttpGetOnSpec(RequestSpecification requestSpecification){
        response = RestAssured.given().log().all().spec(requestSpecification).when().get();
    }
}
