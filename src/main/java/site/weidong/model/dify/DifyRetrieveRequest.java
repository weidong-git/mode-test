package site.weidong.model.dify;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "知识库内容检索请求")
public class DifyRetrieveRequest {

    @Schema(description = "检索问题/关键词", example = "盗窃罪如何量刑")
    private String query;

    @Schema(description = "返回的最大分段数", example = "3")
    private Integer topK;

    @Schema(description = "是否启用相似度阈值过滤", example = "false")
    private Boolean scoreThresholdEnabled;

    @Schema(description = "最低相似度分数（启用阈值时生效）", example = "0.5")
    private Double scoreThreshold;

    @Schema(description = "是否启用重排序", example = "false")
    private Boolean rerankingEnable;

    @Schema(description = "检索方式：semantic_search / keyword_search / hybrid_search / full_text_search", example = "semantic_search")
    private String searchMethod;
}
