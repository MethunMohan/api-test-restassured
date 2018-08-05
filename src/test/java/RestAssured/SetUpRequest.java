package RestAssured;

/**
 * Contains generic methods to setup a request i.e. setting up URI,Headers,Cookies,Body and holds static variables to be used in Test classess
 * Please Note: As the given assignment required just URI only one method stays here
 *
 * @author methunmohan
 */
public class SetUpRequest {
    public static String URI;

    /**
     * This method adds URI parameters and stores it in the static variable URI which can be used to build a Request Specification
     * @param baseURI
     * @param basePath
     * @return
     */
    public static String addURIParameters(String baseURI, String basePath){
        return URI = baseURI + basePath;
    }

}
