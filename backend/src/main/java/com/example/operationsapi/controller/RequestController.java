package com.example.operationsapi.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.operationsapi.model.OperationsRequest;
import com.example.operationsapi.service.RequestService;

@RestController
@RequestMapping("/api/requests")
public class RequestController {

    private final RequestService service = new RequestService();

    @GetMapping
    public ResponseEntity<?> list() {
        return ResponseEntity.ok(service.listRequests());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getOne(@PathVariable int id) {
        try {
            return ResponseEntity.ok(service.findRequestById(id));
        } catch (IllegalArgumentException error) {
            return ResponseEntity.status(404).body(error.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody CreateRequest body) {
        try {
            OperationsRequest created = service.createRequest(
                body.title(), body.category(),
                body.priority(), body.requester());
            return ResponseEntity.status(201).body(created);
        } catch (IllegalArgumentException error) {
            return ResponseEntity.status(400).body(error.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable int id, @RequestBody UpdateRequest body) {
        try {
            OperationsRequest updated = service.updateRequest(
                id, body.title(), body.category(),
                body.priority(), body.status(), body.requester());
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException error) {
            int code = error.getMessage().equals("Request not found") ? 404 : 400;
            return ResponseEntity.status(code).body(error.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> remove(@PathVariable int id) {
        if (!service.deleteRequest(id)) {
            return ResponseEntity.status(404).body("Request not found");
        }
        return ResponseEntity.ok("Deleted");
    }
}