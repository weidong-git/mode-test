package site.weidong.model.dify;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class DifyDocument {

    private String id;

    private Integer position;

    @JsonProperty("data_source_type")
    private String dataSourceType;

    private String name;

    @JsonProperty("created_at")
    private Long createdAt;

    @JsonProperty("indexing_status")
    private String indexingStatus;

    private Boolean enabled;

    @JsonProperty("display_status")
    private String displayStatus;

    @JsonProperty("word_count")
    private Integer wordCount;

    @JsonProperty("hit_count")
    private Integer hitCount;

    @JsonProperty("doc_form")
    private String docForm;
}
