package utills;

/**
 * Contains methods dealing with Environment parameters are placed here
 * Please Note: Since there is just one URL logic for that is placed here
 *
 * @author methunmohan
 */
public class EnvironmentUtills {

    /**
     * This method is used to get the proper environment URL from the property file
     * @return String URI
     */
    public static String getEnvironment() {

        if (System.getProperty("targetEnvironment").equalsIgnoreCase("sandbox")) {
            return ConfigUtills.getProperty("Base_URI_Sandbox");
        }
        else {
            return "Given environment is not right,Please set targetEnvironment to sandbox in RunTests.java";
        }

    }
}
