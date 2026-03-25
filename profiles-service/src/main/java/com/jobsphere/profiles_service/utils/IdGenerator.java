package com.jobsphere.profiles_service.utils;

import com.jobsphere.profiles_service.enums.IdPrefix;

import java.util.UUID;

public class IdGenerator {

    public static String generateId(){

        return UUID.randomUUID().toString();
    }

    public static String generateIdWithPrefix(IdPrefix prefix){
        return prefix.getPrefix() + "_" + UUID.randomUUID().toString();
    }
}
