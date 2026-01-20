package dataProviders;

import dto.request.SearchBreweriesRequestDTO;
import helpers.SearchBreweriesTestDataHelper;
import org.testng.annotations.DataProvider;

import java.util.Iterator;


public class SearchBreweriesDataProvider {

    @DataProvider(name = "onlyRequiredParamData")
    public static Iterator<SearchBreweriesRequestDTO> onlyRequiredParamData() {
        return SearchBreweriesTestDataHelper.getData(
                SearchBreweriesTestData.SEARCH_QUERY_PARAM_ONLY_1,
                SearchBreweriesTestData.SEARCH_QUERY_PARAM_ONLY_2,
                SearchBreweriesTestData.SEARCH_QUERY_PARAM_ONLY_3
        ).iterator();
    }

    @DataProvider(name = "allParametersData")
    public static Iterator<SearchBreweriesRequestDTO> allParametersData() {
        return SearchBreweriesTestDataHelper.getData(
                SearchBreweriesTestData.ALL_PARAMETERS
        ).iterator();
    }

    @DataProvider(name = "partialCaseInsensitiveData")
    public static Iterator<SearchBreweriesRequestDTO> partialCaseInsensitiveData() {
        return SearchBreweriesTestDataHelper.getData(
                SearchBreweriesTestData.PARTIAL_CASE_INSENSITIVE
        ).iterator();
    }

    @DataProvider(name = "nonExistentQueryData")
    public static Iterator<SearchBreweriesRequestDTO> nonExistentQueryData() {
        return SearchBreweriesTestDataHelper.getData(
                SearchBreweriesTestData.NON_EXISTENT
        ).iterator();
    }
}
