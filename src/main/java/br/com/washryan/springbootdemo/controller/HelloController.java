package br.com.washryan.springbootdemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String hello() {
        return "🚀 Spring Boot rodando com sucesso no Tomcat embarcado!";
    }
}
