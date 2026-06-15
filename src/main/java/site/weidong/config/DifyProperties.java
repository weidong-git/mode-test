package site.weidong.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "dify.api")
public class DifyProperties {

    /**
     * Dify 知识库 API 基础地址，需包含 /v1 路径，例如 http://localhost/v1
     */
    private String baseUrl = "http://localhost/v1";

    /**
     * 知识库 API Key，在 Dify 控制台「知识库 → API」中获取
     */
    private String key = "";
}
