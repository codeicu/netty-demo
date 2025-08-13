package org.example.netty.c1;

import java.io.File;
import java.net.URL;

public class ClasspathTest {
    public static void main(String[] args) {
        String pathName = "src/test/resources/data_cp.txt";
        File file = new File(pathName);
        System.out.println(file.exists());

        //获取src/main下的资源
        URL url = ClasspathTest.class.getClassLoader().getResource("logback.xml");
        if (url != null) {
            System.out.println(url.getPath());
        } else {
            System.out.println("资源 logback.xml 未找到");
        }

        // JUnit 平台类依赖已移除，这里不再创建 ClasspathResourceSource
    }
}
