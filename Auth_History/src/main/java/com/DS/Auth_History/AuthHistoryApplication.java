package com.DS.Auth_History;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class AuthHistoryApplication {

	public static void main(String[] args) {
		SpringApplication.run(AuthHistoryApplication.class, args);
	}

}
