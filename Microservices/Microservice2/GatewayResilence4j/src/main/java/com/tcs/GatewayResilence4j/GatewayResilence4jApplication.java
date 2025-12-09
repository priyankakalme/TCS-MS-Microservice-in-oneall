package com.tcs.GatewayResilence4j;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class GatewayResilence4jApplication {

	public static void main(String[] args) {

        SpringApplication.run(GatewayResilence4jApplication.class, args);
	}

}
