package site.weidong.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.util.UriComponentsBuilder;
import site.weidong.model.dify.DifyDatasetListResponse;
import site.weidong.model.dify.DifyDocumentListResponse;
import site.weidong.model.dify.DifyRetrieveRequest;
import site.weidong.model.dify.DifyRetrieveResponse;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class DifyKnowledgeService {

    private final RestClient difyRestClient;

    public DifyKnowledgeService(@Qualifier("difyRestClient") RestClient difyRestClient) {
        this.difyRestClient = difyRestClient;
    }

    /**
     * 获取 Dify 知识库分页列表
     */
    public DifyDatasetListResponse listDatasets(Integer page,
                                                Integer limit,
                                                String keyword,
                                                Boolean includeAll,
                                                List<String> tagIds) {
        UriComponentsBuilder uriBuilder = UriComponentsBuilder.fromPath("/datasets")
                .queryParamIfPresent("page", Optional.ofNullable(page))
                .queryParamIfPresent("limit", Optional.ofNullable(limit))
                .queryParamIfPresent("include_all", Optional.ofNullable(includeAll));

        if (StringUtils.hasText(keyword)) {
            uriBuilder.queryParam("keyword", keyword);
        }
        Optional.ofNullable(tagIds)
                .filter(ids -> !ids.isEmpty())
                .ifPresent(ids -> ids.forEach(tagId -> uriBuilder.queryParam("tag_ids", tagId)));

        return get(uriBuilder.build().toUriString(), DifyDatasetListResponse.class, "知识库列表");
    }

    /**
     * 获取指定知识库下的文档列表
     */
    public DifyDocumentListResponse listDocuments(String datasetId,
                                                  Integer page,
                                                  Integer limit,
                                                  String keyword,
                                                  String status) {
        UriComponentsBuilder uriBuilder = UriComponentsBuilder.fromPath("/datasets/{datasetId}/documents")
                .queryParamIfPresent("page", Optional.ofNullable(page))
                .queryParamIfPresent("limit", Optional.ofNullable(limit));

        if (StringUtils.hasText(keyword)) {
            uriBuilder.queryParam("keyword", keyword);
        }
        if (StringUtils.hasText(status)) {
            uriBuilder.queryParam("status", status);
        }

        return get(uriBuilder.buildAndExpand(datasetId).toUriString(), DifyDocumentListResponse.class, "知识库文档列表");
    }

    /**
     * 检索指定知识库中与问题最相关的分段内容
     */
    public DifyRetrieveResponse retrieve(String datasetId, DifyRetrieveRequest request) {
        if (request == null || !StringUtils.hasText(request.getQuery())) {
            throw new IllegalArgumentException("检索内容 query 不能为空");
        }

        Map<String, Object> body = new HashMap<>();
        body.put("query", request.getQuery().trim());

        Map<String, Object> retrievalModel = new HashMap<>();
        retrievalModel.put("search_method",
                StringUtils.hasText(request.getSearchMethod()) ? request.getSearchMethod() : "semantic_search");
        retrievalModel.put("reranking_enable",
                request.getRerankingEnable() != null ? request.getRerankingEnable() : false);
        retrievalModel.put("top_k", request.getTopK() != null ? request.getTopK() : 3);
        boolean scoreThresholdEnabled = request.getScoreThresholdEnabled() != null && request.getScoreThresholdEnabled();
        retrievalModel.put("score_threshold_enabled", scoreThresholdEnabled);
        if (scoreThresholdEnabled) {
            retrievalModel.put("score_threshold", request.getScoreThreshold() != null ? request.getScoreThreshold() : 0.5);
        }
        body.put("retrieval_model", retrievalModel);

        String path = UriComponentsBuilder.fromPath("/datasets/{datasetId}/retrieve")
                .buildAndExpand(datasetId)
                .toUriString();

        return post(path, body, DifyRetrieveResponse.class, "知识库内容检索");
    }

    private <T> T get(String uri, Class<T> responseType, String action) {
        try {
            return difyRestClient.get()
                    .uri(uri)
                    .retrieve()
                    .body(responseType);
        } catch (RestClientResponseException ex) {
            throw difyApiException(action, ex);
        }
    }

    private <T> T post(String uri, Object body, Class<T> responseType, String action) {
        try {
            return difyRestClient.post()
                    .uri(uri)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(body)
                    .retrieve()
                    .body(responseType);
        } catch (RestClientResponseException ex) {
            throw difyApiException(action, ex);
        }
    }

    private IllegalStateException difyApiException(String action, RestClientResponseException ex) {
        return new IllegalStateException(
                "调用 Dify " + action + " 接口失败: HTTP " + ex.getStatusCode().value() + " - " + ex.getResponseBodyAsString(),
                ex
        );
    }
}
