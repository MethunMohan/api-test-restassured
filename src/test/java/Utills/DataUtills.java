package Utills;

import cucumber.api.DataTable;

import java.util.Map;

/**
 * Contains generic methods which helps in manipulating the data as required
 * Please Note: Only method required for assignment is placed here
 *
 * @author methunmohan
 */
public class DataUtills {

    /**
     * This method converts the cucumber datatable to a map of key value pair
     * @param dataTable
     * @return Map
     */
    public static Map<String,String> convertToMap(final DataTable dataTable){
        Map<String,String> dataMap = dataTable.asMap(String.class,String.class);
        return dataMap;
    }

}
