package site.weidong;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Arrays;

@SpringBootApplication
@MapperScan("site.weidong.mapper")
public class ModeTestApplication {

    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(ModeTestApplication.class);
        if (Arrays.stream(args).noneMatch(arg -> arg.startsWith("--spring.profiles.active"))) {
            app.setAdditionalProfiles("full");
        }
        app.run(args);
    }

}
