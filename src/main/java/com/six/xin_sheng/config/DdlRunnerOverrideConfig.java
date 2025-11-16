//package com.six.xin_sheng.config;
//
//import org.springframework.boot.ApplicationArguments;
//import org.springframework.boot.ApplicationRunner;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
///**
// * 覆盖 MyBatis-Plus 的 ddlApplicationRunner，避免 NullBean 导致的类型不匹配
// */
//@Configuration
//public class DdlRunnerOverrideConfig {
//
//    @Bean("ddlApplicationRunner")
//    public ApplicationRunner ddlApplicationRunnerOverride() {
//        return new ApplicationRunner() {
//            @Override
//            public void run(ApplicationArguments args) throws Exception {
//                // 如果不需要执行任何 DDL，保持空实现即可
//                // 如果你想在启动时运行自定义 ddl，写在这里
//            }
//        };
//    }
//}
