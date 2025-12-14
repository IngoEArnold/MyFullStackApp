package org.easa.userservice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    @GetMapping("/api/users")
    public String getAllUsers() {
        String text;
        text = "Hallo vom User-Service aus dem Docker Container!";
        return text;
    }
}
