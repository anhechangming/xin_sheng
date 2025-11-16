package com.six.xin_sheng;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.DataSourceTransactionManagerAutoConfiguration;

//
@SpringBootApplication
@MapperScan("com.six.xin_sheng.mapper") // 扫描 Mapper 接口包，必须和实际包路径一致
public class XinShengApplication {

    public static void main(String[] args) {
      //  System.setProperty("debug", "true");
        SpringApplication.run(XinShengApplication.class, args);
    }

}
