package com.tcs.boot.restapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
/*
What are microservices? Microservices,
or microservices architecture, is a cloud-native
architectural approach in which a single application is composed of many loosely
  coupled and independently deployable smaller components or services.
  Microservices typically: Have their own technology stack, inclusive of the
  database and data management model.
 */
@SpringBootApplication
@EnableDiscoveryClient
public class DemoProjectForRestfulApiApplication {

	public static void main(String[] args) {

        SpringApplication.run(DemoProjectForRestfulApiApplication.class, args);
	}

}
