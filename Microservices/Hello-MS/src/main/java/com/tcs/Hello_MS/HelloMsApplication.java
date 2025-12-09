package com.tcs.Hello_MS;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class HelloMsApplication {

	public static void main(String[] args) {
		SpringApplication.run(HelloMsApplication.class, args);
	}

}
