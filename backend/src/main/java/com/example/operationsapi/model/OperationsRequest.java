package com.example.operationsapi.model;

public class OperationsRequest {
    private final int id;
    private final String title, category, priority;
    private final String status, requester;

    public OperationsRequest(int id, String title, String category,
            String priority, String status, String requester) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.priority = priority;
        this.status = status;
        this.requester = requester;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public String getPriority() { return priority; }
    public String getStatus() { return status; }
    public String getRequester() { return requester; }
}