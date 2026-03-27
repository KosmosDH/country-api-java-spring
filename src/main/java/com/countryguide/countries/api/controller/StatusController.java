package com.countryguide.countries.api.controller;

import jakarta.servlet.http.HttpServletRequest;
import com.countryguide.countries.api.message.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StatusController {

    @GetMapping("/api")
    public StatusResponse getStatus(HttpServletRequest request) {
        String host = request.getServerName() + ":" + request.getServerPort();
        String protocol = request.getScheme();

        return new StatusResponse(
                "server is running",
                host,
                protocol
        );
    }

    @GetMapping("/api/ping")
    public PingResponse ping() {
        return new PingResponse("pong");
    }
}