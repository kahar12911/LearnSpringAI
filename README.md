# Learn Spring AI

AI-powered chat service built using Spring Boot and Spring AI, integrating OpenAI models with structured JSON responses.

## Features
- Spring Boot REST API
- OpenAI integration using Spring AI
- System and user prompts
- Structured JSON schema responses
- Clean layered architecture (Controller, Service)

## Tech Stack
- Java 17
- Spring Boot
- Spring AI
- OpenAI API
- Maven

## Run Locally
1. Set environment variable:
   OPENAI_API_KEY=your_key_here
2. Start application:
   mvn spring-boot:run
3. Call API:
   GET /api/v1/ai/chat?message=Hello
