package Tests;

import RestAssured.ResponseValidation;
import RestAssured.SendRequest;
import RestAssured.SetUpRequest;
import Utills.EnvironmentUtills;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.junit.Assert;

import java.util.ArrayList;
import java.util.Map;

/**
 * Contains test methods and methods which calls the restassured framework
 *
 * @author methunmohan
 */
public class CategoriesAPI {

    private String URI;
    private RequestSpecification requestSpecification;
    private Response response;

    /**
     * This method is used to set up Categories URI for a particular Category ID
     * @param categoryId Category Id to be passed
     */
    public String setUpCategoriesURL(int categoryId){
        String baseUri = EnvironmentUtills.getEnvironment();
        String basePath = "/Categories/"+ categoryId + "/Details.json?catalouge=false";
        return SetUpRequest.addURIParameters(baseUri,basePath);

    }

    /**
     * This method is used to set up a Request Specification with all the necessary pre requisites
     * Also private variables URI and requestSpecification are set here.
     * @param categoryId Category passed from feature file
     */
    public void setUpCategoriesRequestSpecification(int categoryId){
        URI = setUpCategoriesURL(categoryId);
        requestSpecification = new RequestSpecBuilder()
                .setBaseUri(URI)
                .build();
    }

    /**
     * This method is used to hit the Categories endpoint with the Request Specification variable already set
     * Also private variable response is set here.
     */
    public void hitCategories(){
       response = SendRequest.HttpGetOnSpec(requestSpecification);
    }

    /**
     * This method is used to validate if the categories endpoint responds with the expected status code
     * @param statusCode expected status code
     */
    public void validateCategoriesResponseCode(int statusCode){
        ResponseValidation.validateResponseCode(response,statusCode);
    }

    /**
     * This method validates if the Name = "Carbon credits" and CanRelist = true
     * @param datamap key value pair of Json Path and expected value
     */
    public void validateResponseMatchesJSONPath(Map<String,String> datamap){
        ResponseValidation.validateJSONResponseEqualsExpected(response,datamap);
    }

    /**
     * This method validates if the Promotions element with Name = "Gallery" has a description that contains text "2x larger image"
     * or not.
     * @param element Promotions
     * @param object1 Name = "Gallery"
     * @param object2 Descriptions="2x larger image"
     */
    public void validatePromotionsElement(String element, String object1, String object2)
    {
        boolean status = false;
        ArrayList<String> promotionslist = response.jsonPath().get(element);
        Object[] obj=promotionslist.toArray();

        for(int i=0;i<obj.length;i++){

            if(obj[i].toString().contains(object1)) {
                String[] description = object2.split("=");
                status = obj[i].toString().contains(description[0]) && obj[i].toString().contains(description[1]);
                break;
            }
        }
        Assert.assertTrue("The"+ element +" element with "+object1 +" does not contain text"+ object2,status);
    }
}
