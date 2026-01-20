package api;

import dto.request.SearchBreweriesRequestDTO;
import dto.response.BreweryResponseDTO;
import io.qameta.allure.Step;
import io.restassured.specification.RequestSpecification;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class BrewRequest extends AbstractRequest {

    private static final String BASE_BREWERIES_URL = "/v1/breweries";

    //TODO:Think of a better way to implement it (putIfNotNull looks not very good, especially for every future field)
    @Step("Search breweries by request \"{request}\"")
    public List<BreweryResponseDTO> searchBreweries(SearchBreweriesRequestDTO request, int expectedStatusCode) {
        Map<String, Object> queryParams = new java.util.HashMap<>();
        putIfNotNull(queryParams, "query", request.getQuery());
        putIfNotNull(queryParams, "per_page", request.getPerPage());
        putIfNotNull(queryParams, "page", request.getPage());

        RequestSpecification requestSpecification = given().queryParams(queryParams);

        return get(BASE_BREWERIES_URL + "/search", requestSpecification, expectedStatusCode)
                .jsonPath()
                .getList(".", BreweryResponseDTO.class);
    }
}
