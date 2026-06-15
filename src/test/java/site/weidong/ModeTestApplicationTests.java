//package site.weidong;
//
//import dev.langchain4j.community.model.dashscope.QwenChatModel;
//import dev.langchain4j.community.model.dashscope.WanxImageModel;
//import dev.langchain4j.data.image.Image;
//import dev.langchain4j.data.message.AiMessage;
//import dev.langchain4j.data.message.UserMessage;
//import dev.langchain4j.memory.chat.MessageWindowChatMemory;
//import dev.langchain4j.model.chat.response.ChatResponse;
//import dev.langchain4j.model.ollama.OllamaChatModel;
//import dev.langchain4j.model.openai.OpenAiChatModel;
//import dev.langchain4j.model.output.Response;
//import dev.langchain4j.service.AiServices;
//import dev.langchain4j.service.spring.AiService;
//import jakarta.annotation.Resource;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import site.weidong.agent.DongDongAgent;
//import site.weidong.service.Assistant;
//import site.weidong.service.MemoryChatAssistant;
//import site.weidong.service.SeparateChatAssistant;
//
//import java.awt.*;
//import java.util.Arrays;
//
//@SpringBootTest
//class ModeTestApplicationTests {
//
////    @Autowired
////    private OpenAiChatModel openAiChatModel;
//
//    /*@Autowired
//    private OllamaChatModel ollamaChatModel;*/
//
//    /**
//     * 通义千问大模型
//     */
//    @Autowired
//    private QwenChatModel qwenChatModel;
//
//    @Test
//    void contextLoads() {
//        String res = qwenChatModel.chat("你是什么模型");
//        System.out.println("==================="+ res);
//    }
//
//    @Test
//    public void testDashScopeWanx(){
//        WanxImageModel wanxImageModel = WanxImageModel.builder()
//                .modelName("wanx2.1-t2i-plus")
//                .apiKey(System.getenv("DASH_SCOPE_API_KEY"))
//                .build();
//        Response<Image> response = wanxImageModel.generate("奇幻森林精灵：在一片弥漫着轻柔薄雾的\n" +
//                "                古老森林深处，阳光透过茂密枝叶洒下金色光斑。一位身材娇小、长着透明薄翼的精灵少女站在一朵硕大的蘑菇上。她\n" +
//                "                有着海藻般的绿色长发，发间点缀着蓝色的小花，皮肤泛着珍珠般的微光。身上穿着由翠绿树叶和白色藤蔓编织而成的\n" +
//                "                连衣裙，手中捧着一颗散发着柔和光芒的水晶球，周围环绕着五彩斑斓的蝴蝶，脚下是铺满苔藓的地面，蘑菇和蕨类植\n" +
//                "                物丛生，营造出神秘而梦幻的氛围。");
//        System.out.println(response.content().url());
//    }
//
//    @Test
//    public void testChat(){
//        Assistant assistant = AiServices.create(Assistant.class, qwenChatModel);
//        System.out.println(assistant.chat("你是哪个模型？"));
//    }
//
//    @Autowired
//    private Assistant assistant;
//
//    @Test
//    public void testSpringAiService(){
//        String chat = assistant.chat("你是哪个模型?");
//        System.out.println("=================================:"+chat);
//    }
//
//
//    @Test
//    public void testChatMemory() {
//        //第一轮对话
//        UserMessage userMessage1 = UserMessage.userMessage("我是了乐乐");
//        ChatResponse chatResponse1 = qwenChatModel.chat(userMessage1);
//        AiMessage aiMessage1 = chatResponse1.aiMessage();
//        //输出大语言模型的回复
//        System.out.println(aiMessage1.text());
//        //第二轮对话
//        UserMessage userMessage2 = UserMessage.userMessage("你知道我是谁吗");
//        ChatResponse chatResponse2 = qwenChatModel.chat(Arrays.asList(userMessage1,
//                aiMessage1, userMessage2));
//        AiMessage aiMessage2 = chatResponse2.aiMessage();
//        //输出大语言模型的回复
//        System.out.println(aiMessage2.text());
//    }
//
//    @Test
//    public void testChatMemory3() {
//        //创建chatMemory
//        MessageWindowChatMemory chatMemory = MessageWindowChatMemory.withMaxMessages(10);
//        //创建AIService
//        Assistant assistant = AiServices
//                .builder(Assistant.class)
//                .chatLanguageModel(qwenChatModel)
//                .chatMemory(chatMemory)
//                .build();
//        //调用service的接口
//        String answer1 = assistant.chat("我是乐乐");
//        System.out.println(answer1);
//        String answer2 = assistant.chat("我是谁");
//        System.out.println(answer2);
//    }
//
//    @Autowired
//    private MemoryChatAssistant memoryChatAssistant;
//
//    @Test
//    public void testChatMemory4() {
//        String answer1 = memoryChatAssistant.chat("我是环环");
//        System.out.println(answer1);
//        String answer2 = memoryChatAssistant.chat("我是谁");
//        System.out.println(answer2);
//    }
//
//    @Autowired
//    private SeparateChatAssistant separateChatAssistant;
//    @Test
//    public void testChatMemory5() {
//        String answer1 = separateChatAssistant.chat(1,"我是东东");
//        System.out.println(answer1);
//        String answer2 = separateChatAssistant.chat(1,"我是谁");
//        System.out.println(answer2);
//        String answer3 = separateChatAssistant.chat(2,"我是谁");
//        System.out.println(answer3);
//    }
//
//    @Test
//    public void testSystemMessage() {
//        String answer = separateChatAssistant.chat(3,"今天天气怎么样？");
//        System.out.println(answer);
//    }
//
//    @Test
//    public void testUserMessage() {
//        String answer = memoryChatAssistant.chat("我是乐乐");
//        System.out.println(answer);
//    }
//
//    @Test
//    public void testV() {
//        String answer1 = separateChatAssistant.chat(1, "我是乐乐");
//        System.out.println(answer1);
//        String answer2 = separateChatAssistant.chat(1, "我是谁");
//        System.out.println(answer2);
//    }
//
//    @Test
//    public void testUserInfo() {
//        String answer = separateChatAssistant.chat(1, "我是谁，我多大了", "翠花", 18);
//        System.out.println(answer);
//    }
//
//    @Resource
//    private DongDongAgent dongDongAgent;
//
//    @Test
//    public void testCalculatorTools() {
//        String answer = dongDongAgent.chat(1L, "1+2等于几，475695037565的平方根是多少？");
//        //答案：3，689706.4865
//        System.out.println(answer);
//    }
//}
