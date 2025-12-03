package com.mw.restapi.dto;

public record ProductResponse(
    Long id,
    String name,
    Double price,
    Integer stock
) {}