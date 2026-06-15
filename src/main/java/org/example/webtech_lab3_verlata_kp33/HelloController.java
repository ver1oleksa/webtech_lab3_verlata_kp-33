package org.example.webtech_lab3_verlata_kp33;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Verlata Oleksa KP-33";
    }
}
