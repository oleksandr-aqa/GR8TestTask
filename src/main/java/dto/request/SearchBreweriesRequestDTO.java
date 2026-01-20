package dto.request;

import lombok.Builder;
import lombok.Data;
import lombok.NonNull;

@Data
@Builder
public class SearchBreweriesRequestDTO {
    @NonNull
    private String query;
    private Integer perPage;
    private Integer page;
}
