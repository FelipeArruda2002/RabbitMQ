package com.felipe.arruda.producer_service.rabbitmq.controller;

import com.felipe.arruda.producer_service.rabbitmq.service.HelloWorldService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hello-world")
public class HelloWorldController {

    private final HelloWorldService service;

    public HelloWorldController(HelloWorldService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<String> produceMessage() {
        service.produceMessage();
        ;
        return ResponseEntity.ok().body("Sending message");
    }

}
