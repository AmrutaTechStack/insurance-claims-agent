# Autonomous Insurance Claims Processing Agent (Lite)

## 📌 Overview
This project implements a lightweight autonomous agent that processes FNOL (First Notice of Loss) insurance claim documents.

The system automatically:
- Extracts key information from TXT/PDF files
- Validates mandatory fields
- Detects missing or inconsistent data
- Applies rule-based routing
- Returns structured JSON with reasoning

The goal is to simulate how insurance companies can automate claim intake and triage.

## 🏗 Architecture
This solution uses a **single Spring Boot application** with modular design.

Flow: Controller → Processing Service → Extraction → Validation → Routing

Components:
- ClaimController → REST API endpoint
- ClaimProcessingService → Orchestrates the workflow
- TextExtractorService → Reads TXT/PDF and parses fields
- ValidationService → Checks mandatory fields
- RoutingService → Applies business rules
- Swagger → API documentation

This design keeps the application simple while allowing easy future migration to microservices if needed.

## ⚙️ Tech Stack
- Java 17
- Spring Boot
- Maven
- Apache PDFBox (PDF parsing)
- Swagger / OpenAPI (springdoc)

## 📂 Project Structure
```
insurance-claims-agent/
│
├── src/
│ └── main/
│ ├── java/
│ │ └── com/synapx/
│ │ ├── controller/
│ │ │ └── ClaimController.java
│ │ ├── service/
│ │ │ ├── ClaimProcessingService.java
│ │ │ ├── TextExtractorService.java
│ │ │ ├── ValidationService.java
│ │ │ └── RoutingService.java
│ │ └── model/
│ │ ├── ClaimData.java
│ │ └── ClaimResponse.java
│ │
│ └── resources/
│ ├── application.properties
│ └── (Swagger/OpenAPI config, if any)
│
├── input/ ← Input files for testing (TXT & PDF)
│ ├── fnol-automobile-claim.txt
│ └── fnol-automobile-claim.pdf
│
├── screenshots/ ← Screenshots for README
│ ├── swagger-ui.png
│ └── response.png
│
├── pom.xml
└── README.md
```
> ✅ Both TXT and PDF files can be used for testing.

## 📑 Fields Extracted
- Policy Number
- Policyholder Name
- Effective Dates
- Date, Time, Location
- Description
- Asset Type, Asset ID, Estimated Damage
- Claim Type, Attachments, Initial Estimate

## 🚦 Routing Rules Implemented
| Condition                        | Route             |
|---------------------------------|-----------------|
| Estimated Damage < 25,000        | Fast-track       |
| Missing mandatory fields         | Manual Review    |
| Description contains fraud words | Investigation Flag |
| Claim Type = injury              | Specialist Queue |

## ▶️ How to Run
1. Clone repository:
   git clone <your-repo-url>
   cd insurance-claims-agent

2. Start application:

or run from IntelliJ → Run Application

## 📘 Swagger UI
After starting the app, open:

http://localhost:8080/swagger-ui.html

You can test the API directly from the browser.

## 🧪 How to Test
Input files are provided in the `input/` folder:

input/fnol-automobile-claim.txt
input/fnol-automobile-claim.pdf

Call the API:
POST http://localhost:8080/claim/process?path=input/fnol-automobile-claim.txt
POST http://localhost:8080/claim/process?path=input/fnol-automobile-claim.pdf

Body → none

## 📄 Sample Input
Policy Number: POL12345
Policyholder Name: Anush Kumar
Effective Dates: 01-01-2025 to 01-01-2026

Date: 04-02-2026
Time: 10:30 AM
Location: Bangalore
Description: Minor accident while parking

Asset Type: Car
Asset ID: KA01AB1234
Estimated Damage: 15000

Claim Type: vehicle
Attachments: photos
Initial Estimate: 15000


## 📤 Sample Output
```json
{
  "extractedFields": {
    "policyNumber": "POL12345",
    "policyholderName": "Anush Kumar",
    "claimType": "vehicle",
    "estimatedDamage": 15000
  },
  "missingFields": [],
  "recommendedRoute": "Fast-track",
  "reasoning": "Damage below 25k threshold"
}

📸 Screenshots
Swagger UI

API Response

✅ Screenshots demonstrate the working API and response.

## 🤖 AI-assisted Coding
- Used ChatGPT to plan project structure, design workflow, and write initial code snippets.
- Used GitHub Copilot to accelerate service and controller implementation.

🚀 Future Improvements

OCR support for scanned PDFs

ML-based fraud detection

Asynchronous processing

Cloud deployment

Convert modules into independent microservices if scaling is required

👤 Author
Amruta Kumar Dash 
