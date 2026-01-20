package dataProviders;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import dto.BreweryTestDataDTO;
import org.testng.annotations.DataProvider;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class SearchBreweriesDataProvider {

    private static final ObjectMapper mapper = new ObjectMapper();
    private static final String JSON_FILE = "src/test/resources/brewery_test_data.json";

    @DataProvider(name = "onlyRequiredParamData")
    public static Iterator<BreweryTestDataDTO> onlyRequiredParamData() {
        return getTestDataByKeys(
                "SEARCH_QUERY_PARAM_ONLY_1",
                "SEARCH_QUERY_PARAM_ONLY_2",
                "SEARCH_QUERY_PARAM_ONLY_3"
        ).iterator();
    }

    @DataProvider(name = "allParametersData")
    public static Iterator<BreweryTestDataDTO> allParametersData() {
        return getTestDataByKeys(
                "ALL_PARAMETERS"
        ).iterator();
    }

    @DataProvider(name = "partialCaseInsensitiveData")
    public static Iterator<BreweryTestDataDTO> partialCaseInsensitiveData() {
        return getTestDataByKeys(
                "PARTIAL_CASE_INSENSITIVE"
        ).iterator();
    }

    @DataProvider(name = "nonExistentQueryData")
    public static Iterator<BreweryTestDataDTO> nonExistentQueryData() {
        return getTestDataByKeys(
                "NON_EXISTENT"
        ).iterator();
    }

    private static List<BreweryTestDataDTO> getTestDataByKeys(String... keys) {
        try {
            JsonNode root = mapper.readTree(new File(JSON_FILE));
            List<BreweryTestDataDTO> result = new ArrayList<>();

            for (String key : keys) {
                if (!root.has(key)) {
                    throw new RuntimeException("Key not found in JSON: " + key);
                }
                JsonNode node = root.get(key);
                BreweryTestDataDTO data = BreweryTestDataDTO.builder()
                        .query(node.has("query") ? node.get("query").asText() : null)
                        .perPage(node.has("perPage") ? node.get("perPage").asInt() : null)
                        .page(node.has("page") ? node.get("page").asInt() : null)
                        .build();
                result.add(data);
            }
            return result;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
