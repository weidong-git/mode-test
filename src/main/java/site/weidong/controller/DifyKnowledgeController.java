package site.weidong.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import site.weidong.model.dify.DifyDatasetListResponse;
import site.weidong.model.dify.DifyDocumentListResponse;
import site.weidong.model.dify.DifyRetrieveRequest;
import site.weidong.model.dify.DifyRetrieveResponse;
import site.weidong.service.DifyKnowledgeService;

import java.util.List;

@Tag(name = "Dify 知识库")
@RestController
@RequestMapping("/dify/knowledge")
public class DifyKnowledgeController {

    private final DifyKnowledgeService difyKnowledgeService;

    public DifyKnowledgeController(DifyKnowledgeService difyKnowledgeService) {
        this.difyKnowledgeService = difyKnowledgeService;
    }

    @Operation(summary = "获取知识库列表", description = "代理调用本地 Dify 知识库 API，支持分页与关键词筛选")
    @GetMapping("/datasets")
    public DifyDatasetListResponse listDatasets(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "20") Integer limit,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false, defaultValue = "false") Boolean includeAll,
            @RequestParam(required = false) List<String> tagIds) {
        return difyKnowledgeService.listDatasets(page, limit, keyword, includeAll, tagIds);
    }

    @Operation(summary = "获取知识库文档列表", description = "查询指定知识库下有哪些文档")
    @GetMapping("/datasets/{datasetId}/documents")
    public DifyDocumentListResponse listDocuments(
            @Parameter(description = "知识库 ID") @PathVariable String datasetId,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "20") Integer limit,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String status) {
        return difyKnowledgeService.listDocuments(datasetId, page, limit, keyword, status);
    }

    @Operation(summary = "检索知识库内容", description = "根据问题检索指定知识库中最相关的文本分段")
    @PostMapping("/datasets/{datasetId}/retrieve")
    public DifyRetrieveResponse retrieve(
            @Parameter(description = "知识库 ID") @PathVariable String datasetId,
            @RequestBody DifyRetrieveRequest request) {
        return difyKnowledgeService.retrieve(datasetId, request);
    }
}
