package site.weidong.model.dify;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class DifyRetrieveDocument {

    private String id;

    private String name;

    @JsonProperty("data_source_type")
    private String dataSourceType;
}
