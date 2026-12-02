package com.doaatawfik.config;

import com.doaatawfik.Main;
import com.doaatawfik.utility.TestUtility;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackageClasses = Main.class)
public class AppConfig {

    @Bean
    public TestUtility testUtility() {
        return new TestUtility();
    }

}
