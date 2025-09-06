package com.example.SpringAuthenticationExample;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages= {"com.example.dto", "com.example.service","com.example.response", "com.example.controller", "com.example.config" })
@EntityScan(basePackages = {"com.example.entity"})
@EnableJpaRepositories("com.example.repository")
public class SpringAuthenticationExampleApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringAuthenticationExampleApplication.class, args);
	}

}
