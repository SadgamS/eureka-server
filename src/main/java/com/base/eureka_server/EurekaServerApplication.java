package com.base.eureka_server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * Eureka Server Application
 * <p>
 * Service Discovery for E-commerce Microservices Architecture
 * <p>
 * Clean Architecture Principles:
 * - Single Responsibility: Only handles service registration and discovery
 * - Infrastructure Layer: Pure infrastructure component
 * - No Business Logic: This is a framework component
 * <p>
 * Clean Code Principles:
 * - Minimal Code: Netflix Eureka handles everything
 * - Self-documenting: Clear what this class does
 * - No unnecessary complexity
 * <p>
 * Responsibilities:
 * - Service Registration: Microservices register themselves here
 * - Service Discovery: Services find each other through this registry
 * - Health Monitoring: Checks if services are alive
 * - Load Balancing: Provides service instances for client-side load balancing
 *
 * @author SadgamS
 * @version 1.0.0
 * @since 2026-02-16
 */
@SpringBootApplication
@EnableEurekaServer
public class EurekaServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(EurekaServerApplication.class, args);
    }

}
