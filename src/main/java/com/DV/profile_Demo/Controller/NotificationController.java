package com.DV.profile_Demo.Controller;


import com.DV.profile_Demo.Service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/notification")
public class NotificationController {


    @Autowired
    private NotificationService notificationService;

    @PostMapping("")
    public ResponseEntity<String> SendNotification(){
        String message= notificationService.send();

        return ResponseEntity.ok(message);
    }
}
