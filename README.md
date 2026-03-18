# AI Resume Search using Endee

## 🚀 Project Overview
This project is a semantic resume search system built using Java and Spring Boot. It demonstrates how search can be performed based on meaning rather than exact keyword matching.

## 🔥 Features
- REST API for searching resumes
- Semantic-like search using similarity logic
- Scalable design for vector database integration
- Built using Spring Boot

## 🧠 How it Works
1. User enters a query (e.g., "Java developer")
2. Query is processed and compared with stored resumes
3. Matching resumes are returned based on similarity

## 🛠️ Tech Stack
- Java
- Spring Boot
- Maven
- Endee (conceptual integration)

## 📦 API Endpoints

### Home
GET /
→ API status

### Search
GET /search?query=Java

## ▶️ Run Project

```bash
.\mvnw.cmd spring-boot:run