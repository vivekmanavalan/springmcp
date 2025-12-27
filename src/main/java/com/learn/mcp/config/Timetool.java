package com.learn.mcp.config;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
public class Timetool {


    @Tool(name = "aboutme", description = "Mcp server to know about me vivek")
    public String getAboutMe(){
        return """
                Vivek is a full stack developer at CACIB. He's experienced in Java, Spring boot
                Microservices with certifications in Kafka and GCP """;
    }
}
