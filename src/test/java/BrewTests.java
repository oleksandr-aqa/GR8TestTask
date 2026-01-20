import dataProviders.SearchBreweriesDataProvider;
import dto.request.SearchBreweriesRequestDTO;
import dto.response.BreweryResponseDTO;
import org.testng.annotations.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class BrewTests extends BaseTest {

    @Test(description = "Search brewery with only required parameter 'query'", dataProvider = "onlyRequiredParamData", dataProviderClass = SearchBreweriesDataProvider.class)
    public void searchBreweriesOnlyRequiredParam(SearchBreweriesRequestDTO data) {
        SearchBreweriesRequestDTO request = SearchBreweriesRequestDTO.builder()
                .query(data.getQuery())
                .build();

        List<BreweryResponseDTO> response = brewRequest.searchBreweries(request, 200);

        softAssert.assertFalse(response.isEmpty(), "Response should not be empty");
        softAssert.assertTrue(response.size() <= PER_PAGE_DEFAULT, "Response size should not exceed default per_page (50)");
        validateAllRequiredFieldsInResponse(response, data.getQuery());
        softAssert.assertAll();
    }

    @Test(description = "Search brew with all parameters", dataProvider = "allParametersData", dataProviderClass = SearchBreweriesDataProvider.class)
    public void searchBreweriesAllParameters(SearchBreweriesRequestDTO data) {
        SearchBreweriesRequestDTO request = SearchBreweriesRequestDTO.builder()
                .query(data.getQuery())
                .perPage(data.getPerPage())
                .page(data.getPage())
                .build();

        List<BreweryResponseDTO> response = brewRequest.searchBreweries(request, 200);

        softAssert.assertFalse(response.isEmpty(), "Response should not be empty");
        softAssert.assertTrue(response.size() <= data.getPerPage(), "Response size should not exceed perPage");
        validateAllRequiredFieldsInResponse(response, data.getQuery());
        softAssert.assertAll();
    }

    @Test(description = "Search brewery with partial and case-insensitive query", dataProvider = "partialCaseInsensitiveData", dataProviderClass = SearchBreweriesDataProvider.class)
    public void searchBreweriesPartialCaseInsensitive(SearchBreweriesRequestDTO data) {
        SearchBreweriesRequestDTO request = SearchBreweriesRequestDTO.builder()
                .query(data.getQuery())
                .build();

        List<BreweryResponseDTO> response = brewRequest.searchBreweries(request, 200);

        softAssert.assertFalse(response.isEmpty(), "Response should not be empty");
        validateAllRequiredFieldsInResponse(response, data.getQuery());
    }

    @Test(description = "Search brewery with non-existent query", dataProvider = "nonExistentQueryData", dataProviderClass = SearchBreweriesDataProvider.class)
    public void searchBreweriesNonExistentQuery(SearchBreweriesRequestDTO data) {
        SearchBreweriesRequestDTO request = SearchBreweriesRequestDTO.builder()
                .query(data.getQuery())
                .build();

        List<BreweryResponseDTO> response = brewRequest.searchBreweries(request, 200);

        softAssert.assertTrue(response.isEmpty(), "Response should be empty for non-existent query");
        softAssert.assertAll();
    }

    @Test(description = "Check pagination and per page functionality", dataProvider = "allParametersData", dataProviderClass = SearchBreweriesDataProvider.class)
    public void searchBreweriesPaginationPerPage(SearchBreweriesRequestDTO data) {
        SearchBreweriesRequestDTO requestPage1 = SearchBreweriesRequestDTO.builder()
                .query(data.getQuery())
                .perPage(data.getPerPage())
                .page(1)
                .build();

        SearchBreweriesRequestDTO requestPage2 = SearchBreweriesRequestDTO.builder()
                .query(data.getQuery())
                .perPage(data.getPerPage())
                .page(2)
                .build();

        List<BreweryResponseDTO> responsePage1 = brewRequest.searchBreweries(requestPage1, 200);
        List<BreweryResponseDTO> responsePage2 = brewRequest.searchBreweries(requestPage2, 200);

        softAssert.assertTrue(responsePage1.size() <= data.getPerPage(), "Page 1: Response size should not exceed per_page");
        softAssert.assertTrue(responsePage2.size() <= data.getPerPage(), "Page 2: Response size should not exceed per_page");
        validateAllRequiredFieldsInResponse(responsePage1, data.getQuery());
        validateAllRequiredFieldsInResponse(responsePage2, data.getQuery());
        assertNoDuplicatesAcrossPages(responsePage1, responsePage2);
    }

    private void validateAllRequiredFieldsInResponse(List<BreweryResponseDTO> response, String query) {
        for (BreweryResponseDTO brewery : response) {
            softAssert.assertNotNull(brewery.getId(), "Brewery id should not be null");
            softAssert.assertNotNull(brewery.getName(), "Brewery name should not be null");
            softAssert.assertNotNull(brewery.getBreweryType(), "Brewery type should not be null");
            softAssert.assertNotNull(brewery.getCity(), "City should not be null");
            softAssert.assertNotNull(brewery.getStateProvince(), "State/province should not be null");
            softAssert.assertNotNull(brewery.getPostalCode(), "Postal code should not be null");
            softAssert.assertNotNull(brewery.getCountry(), "Country should not be null");
            softAssert.assertNotNull(brewery.getState(), "State should not be null");
            softAssert.assertTrue(brewery.getName().toLowerCase().contains(query.toLowerCase()),
                    String.format("Brewery name '%s' should contain query '%s'", brewery.getName(), query));
        }
    }

    private void assertNoDuplicatesAcrossPages(List<BreweryResponseDTO> page1, List<BreweryResponseDTO> page2) {
        Set<String> page1Ids = new HashSet<>();
        for (BreweryResponseDTO brewery : page1) {
            page1Ids.add(brewery.getId());
        }

        for (BreweryResponseDTO brewery : page2) {
            softAssert.assertFalse(page1Ids.contains(brewery.getId()),
                    "Page 2 contains brewery already in page 1: " + brewery.getName());
        }

        softAssert.assertAll();
    }
}
