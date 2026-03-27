package com.countryguide.countries.api.message;

public record StatusResponse(
        String status,
        String host,
        String protocol
) {}