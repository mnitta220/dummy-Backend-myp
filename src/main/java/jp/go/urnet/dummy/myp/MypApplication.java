package jp.go.urnet.dummy.myp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"jp.go.urnet.dummy.myp", "jp.go.urnet.dummy.common"})
public class MypApplication {
    public static void main(String[] args) {
        SpringApplication.run(MypApplication.class, args);
    }
}
