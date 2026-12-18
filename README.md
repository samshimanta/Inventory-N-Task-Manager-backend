# Inventory-N-Task-Manager

A Spring Boot backend service designed to track corporate inventory items allocated to employees alongside daily operational tasks.

> **Current Status:** Active early-stage development. Employee CRUD is implemented on the `feature/employee-crud` branch (note the exact branch spelling), with inventory allocations, task workflows, security, and auditing planned next.

## Table of Contents

- [Overview](#overview)
- [Current Status & Roadmap](#current-status--roadmap)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
  - [Prerequisites](#prerequisites)
  - [Environment Configuration](#environment-configuration)
  - [Database Setup (Docker)](#database-setup-docker)
  - [Run the Application](#run-the-application)
- [API Endpoints](#api-endpoints)
- [Git Workflow](#git-workflow)
- [License](#license)

## Overview

In corporate offices, hardware, peripherals, and office assets are frequently issued to staff without a single source of truth—while day-to-day follow-ups live in scattered notes. **Inventory-N-Task-Manager** provides a centralized REST backend to manage employee records, track allocated items, and coordinate daily tasks.

## Current Status & Roadmap

- **Completed (on `feature/empoyee-crud`):** Employee CRUD operations (`/api/employees`).
- **Planned:**
  - Inventory item check-in / check-out and allocation history
  - Low-stock alerts and threshold monitoring
  - Role-based access control (RBAC) & authentication (JWT / OAuth 2.0)
  - Task assignment, prioritization, and status transitions
  - Audit logs for inventory and task mutations

## Tech Stack

- **Runtime & Framework:** Java 25, Spring Boot 4.1.1
- **Persistence:** Spring Data JPA, PostgreSQL
- **Build Tool:** Maven
- **Containerization & DB Tooling:** Docker, pgAdmin

## Project Structure

```text
Inventory-N-Task-Manager/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── ... (controller, service, repository, entity, dto packages)
│   │   └── resources/
│   │       ├── application.properties
│   │       
│   └── test/
│       └── java/
├── env.example
├── pom.xml
└── README.md
