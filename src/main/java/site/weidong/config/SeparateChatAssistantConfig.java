//package site.weidong.config;
//
//import dev.langchain4j.memory.chat.ChatMemoryProvider;
//import dev.langchain4j.memory.chat.MessageWindowChatMemory;
//import jakarta.annotation.Resource;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import site.weidong.service.MongoChatMemoryStore;
//
//@Configuration
//public class SeparateChatAssistantConfig {
//
//    //注入持久化对象
//    @Resource
//    private MongoChatMemoryStore mongoChatMemoryStore;
//    @Bean
//    ChatMemoryProvider chatMemoryProvider() {
//        return memoryId -> MessageWindowChatMemory.builder()
//                .id(memoryId)
//                .maxMessages(10)
//                .chatMemoryStore(mongoChatMemoryStore)
//                .build();
//    }
//}
