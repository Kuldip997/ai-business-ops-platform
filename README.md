# AI-Powered Business Operations Platform

## Purpose
A beginner-friendly prototype for tracking business
operations requests.

## MVP
- Dashboard summary
- Demo login screen
- User-management table
- New operations request form
- Request list with sample data

## Team

| Name | Role |
|------|------|
| Kuldeep Patil | Product Owner |
| Kuldeep Patil | UI / HTML Lead |
| Kuldeep Patil | CSS / Responsive Lead |
| Kuldeep Patil | JavaScript / Integration Lead |
| Kuldeep Patil | Git / QA Coordinator |

## Current class
Class 6 - Backend track and application architecture



## Backend setup
- Track: Java + Spring Boot
- Prerequisites: JDK 21
- Start command (PowerShell): `cd backend` then `.\mvnw.cmd spring-boot:run`
- Health URL: http://localhost:8080/api/health
- Expected response: status UP





## Class 7: service layer
Services: UserService, RequestService
Validation: required fields, allowed priorities
Tests: list, find, create, blank title, invalid priority (all passed)
Remaining: HTTP routes (Class 8)

| Test | Expected | Actual |
|---|---|---|
| List users | Returns sample users | 2 users returned |
| Find user ID 1 | Returns Asha Rao | Asha Rao |
| Find unknown user | User not found error | User not found |
| Create valid request | New request, status Open | 102, Open |
| Blank title | Title is required | Title is required |
| Invalid priority | Low / Medium / High message | Priority must be Low, Medium or High |


## Class 8: CRUD API v1
| Method | Path | Success | Failure |
|---|---|---|---|
| GET | /api/requests | 200 | |
| GET | /api/requests/{id} | 200 | 404 |
| POST | /api/requests | 201 | 400 |
| PUT | /api/requests/{id} | 200 | 404 / 400 |
| DELETE | /api/requests/{id} | 200 | 404 |

Tests: see docs/api-test-results.md
Known limitations: data is in memory and resets on restart; the frontend is not connected to the API yet.
