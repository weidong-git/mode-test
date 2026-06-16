package site.weidong.model.dify;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class DifyRetrieveSegment {

    private String id;

    private Integer position;

    @JsonProperty("document_id")
    private String documentId;

    private String content;

    private String answer;

    @JsonProperty("word_count")
    private Integer wordCount;

    private List<String> keywords;

    @JsonProperty("hit_count")
    private Integer hitCount;
}
