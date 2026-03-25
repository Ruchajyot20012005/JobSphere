package com.jobsphere.discovery_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication

//Turns this Spring Boot app into a Eureka Server.
//Eureka Server = Service Registry in JobSphere
//Responsibilities:
//Accept registrations from microservices (Auth, Profile, etc.)
//Let other services discover running services dynamically
//Show a dashboard (http://localhost:8761) with all registered services
@EnableEurekaServer
public class DiscoveryServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(DiscoveryServiceApplication.class, args);
	}

}
