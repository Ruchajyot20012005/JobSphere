package com.jobsphere.profiles_service.context;



// This class is static holder for holding request specific user data.
public class UserContextHolder {

    //    ThreadLocal stores a separate UserContext per thread.
//    In Spring MVC, each HTTP request is handled by one thread from the thread pool.
//    Since the same thread is used across filters, controllers, and services,
//    UserContext can be accessed anywhere during the request lifecycle.
    private static final ThreadLocal<UserContext> CONTEXT = new ThreadLocal<>();

    //
    public static void setUserContext(UserContext userContext) {
        CONTEXT.set(userContext);
    }

    public static UserContext getUserContext() {
        return CONTEXT.get();
    }

    public static void clearUserContext() {
        CONTEXT.remove();
    }
}
