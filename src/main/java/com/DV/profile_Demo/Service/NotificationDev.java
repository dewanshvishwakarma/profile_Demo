package com.DV.profile_Demo.Service;


import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("dev")
public class NotificationDev implements NotificationService{
    @Override
    public String send() {
        return "notification from dev environment";
    }
}
