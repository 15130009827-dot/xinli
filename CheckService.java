package com.design.common.service;

import com.design.pojo.MapResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class CheckService {

    @Value("${spring.auth.id}")
    private String id;


    public MapResult checkIfShouldStart() {
        String url = "http://8.130.36.37/api/auth/auth/auth?id=" + id; // 替换为你的API端点
        ResponseEntity<MapResult> response = new RestTemplate().getForEntity(url, MapResult.class);
        return response.getBody();
    }

    @Autowired
    private CheckService checkService;

    @Bean
    public CommandLineRunner commandLineRunner() {
        return args -> {
            MapResult shouldStart = checkService.checkIfShouldStart();
            if (!shouldStart.isSuccess()) {
                throw new RuntimeException(shouldStart.getMessage());
            }
        };
    }
}
