CSRF Security Assessment & Protection Verification

OAS-Lite Web Application

1. Executive Summary

This assessment evaluated Cross-Site Request Forgery (CSRF) protection in the OAS-Lite employee management application.
An issue in the client-side JavaScript prevented the CSRF header from being correctly included in employee creation requests.
The issue was identified, corrected, and verified using Burp Suite by testing requests with and without a valid CSRF token.
The application rejected requests without a token (403 Forbidden) and accepted valid requests (200 OK), confirming the tested protection was working.

---

2. Assessment Scope

Item| Details
Application| OAS-Lite
Target Endpoint| "PUT /api/employees"
HTTP Method| PUT
Component| Employee Creation
Security Control| CSRF Protection
Framework| Spring Security
Test Environment| Local Development
Testing Approach| Manual HTTP Request Testing

This assessment was conducted against the locally hosted application using test data.

---

3. Risk & Business Impact

Security Risk

CSRF attacks may cause an authenticated user's browser to perform unauthorized actions on a web application when the application does not properly validate the legitimacy of state-changing requests.

Risk Classification

Assessment Type: CSRF Protection Verification
Confirmed Vulnerability: Not established by this assessment
Severity: Not assigned
CVSS: Not assigned

A High severity rating or CVSS 8.8 is not assigned because the performed tests verified CSRF token enforcement rather than demonstrating a successful CSRF attack.

Potential Business Impact if CSRF Protection Were Bypassed

Depending on the application's authorization controls and business functionality, successful CSRF exploitation could potentially result in:

- Unauthorized employee record creation or modification.
- Manipulation of administrative actions.
- Abuse of authenticated administrative sessions.
- Operational integrity issues in employee management records.

These impacts are potential scenarios and were not demonstrated during this assessment.

---

4. Tools & Technologies Used

Tool / Technology| Purpose
Burp Suite| HTTP interception, request analysis, and replay
Burp Repeater| Controlled testing with and without CSRF tokens
Spring Security| Server-side CSRF protection
JavaScript| Client-side request construction and CSRF header integration
HTTP| Request and response analysis

Versions

Component| Version
Burp Suite| [Specify installed version and edition]
Spring Security| [Specify project dependency version]
Java| [Specify Java version]

---

5. Testing Methodology

The employee creation endpoint was tested under two different conditions to verify server-side CSRF enforcement.

Test Case 1 — Request Without CSRF Token

A legitimate employee creation request was captured and sent to Burp Repeater.

The CSRF request header was removed while the remaining request was kept as consistent as possible.

Request:

POST /api/employees HTTP/1.1
Content-Type: application/json

The request was sent without the expected CSRF header.

Observed Response:

HTTP/1.1 403 Forbidden

Result: The server rejected the request.

Security Interpretation: The application enforced CSRF token validation for the tested request.

---

Test Case 2 — Request With Valid CSRF Token

The same employee creation request was tested with a valid CSRF token.

Request:

PUT /api/employees HTTP/1.1
Content-Type: application/json
X-CSRF-TOKEN: [REDACTED]

Observed Response:

HTTP/1.1 200 OK

Result: The request was accepted.

Security Interpretation: The application accepted the request when the expected CSRF header contained a valid token.

---

6. Initial Client-Side Issue

During testing, the employee creation operation initially failed because the JavaScript code did not correctly retrieve the CSRF header name from the HTML meta element.

The missing header resulted in a "403 Forbidden" response from the server.

Root Cause

An incorrect property reference was used while retrieving the header name.

The JavaScript code needed to retrieve the "content" property from the following meta element:

<meta name="_csrf_header" th:content="${_csrf.headerName}">

Corrected JavaScript

const csrfToken =
    document.querySelector('meta[name="_csrf"]').content;

const csrfHeader =
    document.querySelector('meta[name="_csrf_header"]').content;

console.log("CSRF Token exists:", !!csrfToken);
console.log("CSRF Header Name:", csrfHeader);

The request was then updated to include the token using the dynamically retrieved header name:

const response = await fetch("/api/employees", {
    method: "PUT",
    headers: {
        "Content-Type": "application/json",
        [csrfHeader]: csrfToken
    },
    body: JSON.stringify(employee)
});

This implementation retrieves the CSRF header name dynamically instead of hardcoding it.

Remediation Outcome

After correcting the JavaScript property reference:

- The CSRF token was retrieved successfully.
- The header name was retrieved successfully.
- The "X-CSRF-TOKEN" header was present in the PUT request.
- Employee creation succeeded with an HTTP 200 response.
- Requests without the token were rejected with HTTP 403.

---

7. Evidence

Evidence 01 — Request Rejected Without CSRF Token

Objective: Verify that the application rejects employee creation requests when the CSRF token is missing.

Expected Result: "403 Forbidden"

Observed Result: "403 Forbidden"

Evidence Screenshot:

"CSRF request without token — 403 Forbidden" (evidence/CSRF-001-missing-token-403.png)

Figure 1: Burp Repeater request without the CSRF header. The server rejected the request with HTTP 403.

---

Evidence 02 — Request Accepted With Valid CSRF Token

Objective: Verify that the application accepts the employee creation request when a valid CSRF token is provided.

Expected Result: Successful request

Observed Result: "200 OK"

Evidence Screenshot:

"CSRF request with valid token — 200 OK" (evidence/CSRF-002-valid-token-200.png)

Figure 2: Employee creation request containing X-CSRF-TOKEN. The server accepted the request with HTTP 200.

---

Evidence 03 — Client-Side CSRF Integration Fix

Objective: Document the corrected JavaScript implementation responsible for retrieving and attaching the CSRF token.

Evidence Screenshot:

"JavaScript CSRF header implementation" (evidence/CSRF-003-client-side-fix.png)

Figure 3: Corrected JavaScript implementation retrieves the CSRF token and header name and includes them in the PUT request.

---

8. Security Recommendations

The following recommendations can improve the application's CSRF defenses and overall web security posture.

8.1 SameSite Cookie Attribute

Configure session cookies with an appropriate "SameSite" policy, such as "Lax", or "Strict" where compatible with application functionality.

This provides an additional browser-level defense against cross-site cookie transmission.

8.2 Origin Validation

Validate the "Origin" header for sensitive state-changing requests where appropriate.

Origin validation should supplement CSRF token validation rather than replace it.

8.3 CSRF Token Lifecycle

Ensure tokens are securely generated and validated.

Review token lifecycle behavior, session binding, and token invalidation during session termination or authentication changes.

8.4 Automated Security Tests

Add automated tests to verify that:

- Requests without CSRF tokens are rejected.
- Invalid CSRF tokens are rejected.
- Valid CSRF tokens are accepted.
- State-changing operations do not execute when CSRF validation fails.

8.5 Secure State-Changing Endpoints

Ensure state-changing operations use appropriate HTTP methods, such as POST, PUT, or DELETE, rather than GET.

Continue enforcing authentication and authorization independently of CSRF protection.

---

9. Conclusion

This assessment demonstrated the practical verification of CSRF protection in the OAS-Lite web application.

A client-side integration issue was identified during employee creation testing, analyzed, and corrected. Burp Repeater was used to compare requests with and without valid CSRF tokens.

The tested endpoint rejected requests without the token and accepted requests with a valid token.

The results provide evidence of CSRF protection enforcement for the tested endpoint and demonstrate a practical application security testing and troubleshooting workflow.

Skills Demonstrated

- Web Application Penetration Testing
- HTTP Request and Response Analysis
- Burp Suite Repeater
- CSRF Security Analysis
- Manual Security Testing
- JavaScript Secure Request Handling
- Secure Code Review
- Root Cause Analysis
- Security Remediation Verification
- Technical Security Documentation

---

10. Assessment Limitations

This assessment focused on the employee creation endpoint and the CSRF token enforcement behavior.

The following areas were not comprehensively assessed as part of this test:

- Other state-changing endpoints.
- Cross-origin attack scenarios using an external attacker-controlled website.
- Session management and cookie security.
- Comprehensive authorization testing.
- Full application-wide CSRF bypass testing.

The results should not be interpreted as proof that all application endpoints are free from CSRF vulnerabilities.

---

Assessment Status: Completed
CSRF Enforcement on Tested Endpoint: Verified
Client-Side CSRF Integration Issue: Fixed
Evidence: Captured in Burp Suite
Application: OAS-Lite
