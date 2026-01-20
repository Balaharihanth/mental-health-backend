package com.project.health;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication
public class HealthSupportApplication {

	public static void main(String[] args) {
		SpringApplication.run(HealthSupportApplication.class, args);
	}

}

