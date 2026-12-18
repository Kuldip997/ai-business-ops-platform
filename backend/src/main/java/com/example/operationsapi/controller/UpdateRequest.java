package com.example.operationsapi.controller;

public record UpdateRequest(
    String title,
    String category,
    String priority,
    String status,
    String requester
) {}