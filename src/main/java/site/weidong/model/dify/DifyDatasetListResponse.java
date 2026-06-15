package site.weidong.model.dify;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class DifyDatasetListResponse {

    private List<DifyDataset> data;

    @JsonProperty("has_more")
    private Boolean hasMore;

    private Integer limit;

    private Integer total;

    private Integer page;
}
