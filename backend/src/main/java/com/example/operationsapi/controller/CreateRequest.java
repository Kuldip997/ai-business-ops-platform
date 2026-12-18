package com.example.operationsapi.controller;

public record CreateRequest(
    String title,
    String category,
    String priority,
    String requester
) {}