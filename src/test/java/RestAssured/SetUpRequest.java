package RestAssured;

/**
 * Contains generic methods to setup a request i.e. setting up URI,Headers,Cookies,Body and holds static variables to be used in Test classess
 * Please Note: As the given assignment required just URI only one method stays here
 *
 * @author methunmohan
 */
public class SetUpRequest {

    /**
     * This method adds up URI parameters which can be used to build a Request Specification
     * @param baseURI an absolute URI
     * @param basePath resource path
     * @return
     */
    public static String addURIParameters(String baseURI, String basePath){
        return baseURI + basePath;
    }
}
