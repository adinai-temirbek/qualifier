package com.example.qualifier.sender;


import com.example.qualifier.sender.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notify")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService){
        this.notificationService = notificationService;
    }

    @PostMapping("/email")
    public ResponseEntity<String> notifyEmail(@RequestParam String to, @RequestBody String message){
        notificationService.notifyByEmail(to, message);
        return ResponseEntity.ok("Email notification sent");
    }

    @PostMapping("/sms")
    public ResponseEntity<String> notifySms(@RequestParam String to, @RequestBody String message){
        notificationService.notifyBySms(to, message);
        return ResponseEntity.ok("SMS notification sent");
    }
}
