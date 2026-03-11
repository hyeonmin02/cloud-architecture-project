package com.example.demo.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.actuate.info.Info;
import org.springframework.boot.actuate.info.InfoContributor;
import org.springframework.stereotype.Component;

@Component
public class TeamInfoContributor implements InfoContributor {

    @Value("${team-name:unknown}")
    private String teamName;

    @Override
    public void contribute(Info.Builder builder) {
        builder.withDetail("team-name",teamName);
    }
}
