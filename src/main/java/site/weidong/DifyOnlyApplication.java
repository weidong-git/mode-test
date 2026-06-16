package site.weidong;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.data.mongo.MongoDataAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.mongo.MongoAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;
import site.weidong.config.DifyConfig;
import site.weidong.controller.DifyKnowledgeController;
import site.weidong.controller.DongDongController;
import site.weidong.service.DifyKnowledgeService;

/**
 * 仅启动 Dify 知识库相关接口，跳过 MongoDB / MySQL / Pinecone / 大模型等依赖。
 */
@SpringBootApplication(exclude = {
        DataSourceAutoConfiguration.class,
        MongoAutoConfiguration.class,
        MongoDataAutoConfiguration.class
}, excludeName = {
        "dev.langchain4j.community.dashscope.spring.AutoConfig",
        "dev.langchain4j.spring.LangChain4jAutoConfig",
        "dev.langchain4j.openai.spring.AutoConfig",
        "dev.langchain4j.ollama.spring.AutoConfig",
        "com.baomidou.mybatisplus.autoconfigure.MybatisPlusAutoConfiguration"
})
@ComponentScan(basePackageClasses = {
        DifyConfig.class,
        DifyKnowledgeService.class,
        DifyKnowledgeController.class,
        DongDongController.class
})
public class DifyOnlyApplication {

    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(DifyOnlyApplication.class);
        app.setAdditionalProfiles("dify-only");
        app.run(args);
    }
}
