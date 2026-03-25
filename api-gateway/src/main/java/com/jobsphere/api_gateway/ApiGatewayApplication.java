package com.jobsphere.api_gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication

// is a Spring Cloud annotation that tells your Spring Boot application:
//This service wants to register itself with a Discovery Server (like Eureka, Consul, or Zookeeper)
//and be discoverable by other services.
//When the application starts:
//It reads the Eureka/Consul/Discovery config (application.yml / properties)
//It registers itself with the Discovery Server using its spring.application.name and host/port
//It starts sending heartbeats at regular intervals to let the Discovery Server know it is alive
//Enables other services to discover it by name instead of hardcoding IP/port
@EnableDiscoveryClient
public class ApiGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiGatewayApplication.class, args);
	}

}
