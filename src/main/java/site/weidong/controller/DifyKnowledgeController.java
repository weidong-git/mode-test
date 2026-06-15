package site.weidong.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import site.weidong.model.dify.DifyDatasetListResponse;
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
}
