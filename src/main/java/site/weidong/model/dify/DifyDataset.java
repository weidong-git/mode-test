package site.weidong.model.dify;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class DifyDataset {

    private String id;

    private String name;

    private String description;

    private String provider;

    private String permission;

    @JsonProperty("data_source_type")
    private String dataSourceType;

    @JsonProperty("indexing_technique")
    private String indexingTechnique;

    @JsonProperty("app_count")
    private Integer appCount;

    @JsonProperty("document_count")
    private Integer documentCount;

    @JsonProperty("word_count")
    private Integer wordCount;

    @JsonProperty("created_by")
    private String createdBy;

    @JsonProperty("author_name")
    private String authorName;

    @JsonProperty("created_at")
    private Long createdAt;

    @JsonProperty("updated_by")
    private String updatedBy;

    @JsonProperty("updated_at")
    private Long updatedAt;

    @JsonProperty("embedding_model")
    private String embeddingModel;

    @JsonProperty("embedding_model_provider")
    private String embeddingModelProvider;

    @JsonProperty("embedding_available")
    private Boolean embeddingAvailable;

    @JsonProperty("retrieval_model_dict")
    private Map<String, Object> retrievalModelDict;

    private List<DifyTag> tags;

    @JsonProperty("doc_form")
    private String docForm;

    @JsonProperty("enable_api")
    private Boolean enableApi;

    @JsonProperty("is_multimodal")
    private Boolean isMultimodal;

    @JsonProperty("total_documents")
    private Integer totalDocuments;

    @JsonProperty("total_available_documents")
    private Integer totalAvailableDocuments;
}
