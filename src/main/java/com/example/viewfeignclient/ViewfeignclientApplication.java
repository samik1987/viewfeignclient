package com.example.viewfeignclient;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class ViewfeignclientApplication {

	public static void main(String[] args) {
		SpringApplication.run(ViewfeignclientApplication.class, args);
	}

}
