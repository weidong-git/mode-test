//package site.weidong.service;
//
//import dev.langchain4j.service.MemoryId;
//import dev.langchain4j.service.UserMessage;
//import dev.langchain4j.service.V;
//import dev.langchain4j.service.spring.AiService;
//import dev.langchain4j.service.spring.AiServiceWiringMode;
//import org.springframework.context.annotation.Configuration;
//@AiService(
//        wiringMode = AiServiceWiringMode.EXPLICIT,
//        chatModel = "qwenChatModel",
//        chatMemory = "chatMemory"
//)
//@Configuration
//public interface MemoryChatAssistant {
//
//    @UserMessage("你是我的好朋友，请用上海话回答问题，并且添加一些表情符号。{{message}}")
//    String chat(@V("message") String userMessage);
//
//    @UserMessage("你是我的好朋友，请用四川话回答问题，并且添加一些表情符号。 {{message}}")
//    String chat(@MemoryId int memoryId, @V("message") String userMessage);
//}
