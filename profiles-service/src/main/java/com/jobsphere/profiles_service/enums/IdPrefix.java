package com.jobsphere.profiles_service.enums;

public enum IdPrefix {

    PROFILE("PR"),
    JOB_SEEKER("JS"),
    RECRUITER("RC"),
    EDUCATION("ED"),
    EMPLOYMENT("EM"),
    PREFERENCE("PF"),
    RESUME("RS"),
    SKILLS("SK");

    private final String prefix;

    IdPrefix(String prefix) {
        this.prefix = prefix;
    }

    public String getPrefix() {
        return prefix;
    }
}
