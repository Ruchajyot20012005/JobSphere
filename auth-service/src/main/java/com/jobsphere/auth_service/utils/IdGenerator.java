package com.jobsphere.auth_service.utils;

import org.springframework.stereotype.Component;

import java.util.UUID;

public class IdGenerator {

    public static String generateId(){

//        UUID stands for Universally Unique Identifier.
//        Its a 128-bit value used to uniquely identify objects across systems.
//        UUID v4 provides a simple, reliable way to generate globally unique identifiers without coordination,
//        making it ideal for modern distributed systems. While it has performance and storage trade-offs,
//        these are usually acceptable or mitigated with proper database design.
//        It will never generate the same ID again, even across restarts, machines, or regions.
        return UUID.randomUUID().toString();
    }
}
