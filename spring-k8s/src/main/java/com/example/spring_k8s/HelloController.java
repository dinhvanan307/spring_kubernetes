package com.example.spring_k8s;

import java.net.InetAddress;
import java.net.UnknownHostException;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/helloWorld")
    public String helloWorld() {
        return "Hello World!!";
    }

    @GetMapping("/name")
    public ResponseEntity<String> name() throws UnknownHostException {
        String host = InetAddress.getLocalHost().getHostName();
        return ResponseEntity.ok()
                .header("k8s-host", host)
                .body("Minh");
    }
}