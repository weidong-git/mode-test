package site.weidong.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.util.UriComponentsBuilder;
import site.weidong.model.dify.DifyDatasetListResponse;

import java.util.List;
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

        try {
            return difyRestClient.get()
                    .uri(uriBuilder.build().toUriString())
                    .retrieve()
                    .body(DifyDatasetListResponse.class);
        } catch (RestClientResponseException ex) {
            throw new IllegalStateException(
                    "调用 Dify 知识库列表接口失败: HTTP " + ex.getStatusCode().value() + " - " + ex.getResponseBodyAsString(),
                    ex
            );
        }
    }
}
