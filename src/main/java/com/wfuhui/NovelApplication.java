package com.wfuhui;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 启动类
 */
@SpringBootApplication
public class NovelApplication {

    public static void main(String[] args) {
        SpringApplication.run(NovelApplication.class, args);


//        TODO 启动打开默认浏览器访问（添加以下代码）
        try {
            Runtime.getRuntime().exec("cmd /c start http://localhost:10001");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
