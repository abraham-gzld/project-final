package magd.app_employee.Client;

import java.util.Arrays;
import java.util.List;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import magd.app_employee.Client.dto.CategoryClientResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Slf4j
@Component
@RequiredArgsConstructor
public class CategoryApiClient {

    private final RestClient restClient;

    public List<CategoryClientResponse> getCategories() {
        try {
            CategoryClientResponse[] categories = restClient.get()
                    .uri("/categories")
                    .retrieve()
                    .body(CategoryClientResponse[].class);

            return categories == null ? List.of() : Arrays.asList(categories);
        } catch (RestClientException exception) {
            log.error("Failed to retrieve categories from the external API", exception);
            return List.of();
        }
    }
}
