package com.cra;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
@PropertySource(value = {"classpath:quartz.properties"})
@ComponentScan(basePackages = "com.lms.*")
public class CRSchedulerApplication {

	public static void main(String[] args) {
		SpringApplication.run(CRSchedulerApplication.class, args);
	}

}
