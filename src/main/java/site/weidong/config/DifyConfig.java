package site.weidong.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;

@Configuration
@EnableConfigurationProperties(DifyProperties.class)
public class DifyConfig {

    @Bean("difyRestClient")
    public RestClient difyRestClient(DifyProperties difyProperties) {
        String apiKey = difyProperties.getKey();
        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException(
                    "未配置 Dify API Key。请设置环境变量 DIFY_API_KEY，或在 src/main/resources/application-local.properties 中配置 dify.api.key=你的密钥");
        }
        return RestClient.builder()
                .baseUrl(trimTrailingSlash(difyProperties.getBaseUrl()))
                .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey.trim())
                .defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }

    private static String trimTrailingSlash(String baseUrl) {
        if (baseUrl == null || baseUrl.isBlank()) {
            return "http://localhost/v1";
        }
        return baseUrl.endsWith("/") ? baseUrl.substring(0, baseUrl.length() - 1) : baseUrl;
    }
}
