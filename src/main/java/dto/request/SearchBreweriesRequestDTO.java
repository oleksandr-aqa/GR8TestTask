package dto.request;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SearchBreweriesRequestDTO {
    @NonNull
    private String query;
    private Integer perPage;
    private Integer page;
}
