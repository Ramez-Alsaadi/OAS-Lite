# OAS Lite – Offline Attendance Management System

> Secure, offline-first attendance system built with java & Spring Boot.
> 
> Focused on **Application Security, Authentication & Authorization**.

**Stack:** Java 17 | Spring Boot | Spring Security | H2 Database
**Security Tests:** 6/6 PASSED
**Status:** Under Development

## Table of Contents
- [Security Assessment](#security-assessment)
- [Project Overview](#project-overview)
- [Technologies Used](#technologies-used)
- [Current Features](#current-features)
- [Development Roadmap](#development-roadmap)
- [Application Security Focus](#application-security-focus)
- [GRC Supporting Activities](#grc-supporting-activities)
- [Project Status](#project-status)
- [Author](#author)

## Security Assessment

A security assessment was conducted on **OAS Lite**, focusing on **Authentication and Authorization** controls.

The assessment identified access control weaknesses that were **remediated by implementing Spring Security**, including authentication enforcement and role-based access control (RBAC).

Following remediation, **6 security tests were performed, and all 6 passed (PASS)**, verifying that access restrictions were enforced as expected.


| Item | Result |
|------|--------|
| Assessment | Remediated and Re-tested |
| Test Results | 6/6 PASS |
| Focus Area | Authentication and Authorization |
| Remediation | Spring Security + RBAC |

>📄 View Full Security Assessment Report:(docs/security/authentication-authorization-testing.md)


## Project Overview

**OAS Lite** is a web-based attendance management system built with **Java and Spring Boot**.

The project aims to simplify employee attendance tracking and address operational challenges such as:
-unreliable internet connectivity 
-attendance recording issues.

This project is being developed as a **practical portfolio project**, with a focus on **secure web application development**.

## Technologies Used
| Category | Technologies |
|----------|--------------|
|Backend | Java, Spring Boot, Spring MVC, Spring Data JPA |
|Frontend | HTML, CSS, JavaScript, Thymeleaf |
|Database | H2 Database |
|Build and Tools | Maven, Git and GitHub |


## Current Features

-[x] Employee management.
-[x] Employee registration and management.
-[x] Attendance check-in and check-out.
-[x] Prevention of duplicate check-in operations.
-[x] Prevention of invalid check-out operations.
-[x] Employee active/inactive status handling.
-[x] Attendance dashboard.
-[x] Arabic and English interface.

## Development Roadmap

-[ ] Complete offline attendance recording.
-[ ] Implement reliable synchronization when connectivity is restored.
-[x]Improve authentication and authorization.
-[ ]Perform Web Application Security Testing.
-[x]Test API endpoints and access control.
-[]Document security findings and remediation.

## Application Security Focus

Application security is an important part of this project's development.

**Planned security activities include:**

- Authentication and session security testing.
- Authorization and access control testing.
- Input validation testing.
- API security testing.
- Security testing using Burp Suite.
- Vulnerability documentation and remediation.

## GRC Supporting Activities

Governance, Risk, and Compliance (GRC) practices will support the application security work through:

- Maintaining a security risk register.
- Assessing application security risks.
- Mapping relevant security risks to applicable NCA Essential Cybersecurity Controls (ECC).
- Documenting security controls and remediation evidence.

> Disclaimer: This project does not claim NCA compliance or certification.

## Project Status

**Status:** Under Development

OAS Lite is an educational and portfolio project. Some planned features and security assessments are still in progress.

## Author

**Ramez Alsaadi**

Cybersecurity Student | Application Security & Web Security

> Building secure applications, not just working applications.
GitHub: https://github.com/Ramez-Alsaadi
