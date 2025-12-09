package com.tcs.HelloService_resl4j;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class HelloServiceResl4jApplication {

	public static void main(String[] args) {
		SpringApplication.run(HelloServiceResl4jApplication.class, args);
	}

}
