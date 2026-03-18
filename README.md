#  Smart Resume Finder (AI-Powered Search)

##  Project Overview
Smart Resume Finder is a web-based application that enables users to search resumes across multiple domains such as Engineering, Medical, Teaching, and Business.

This project demonstrates a simplified version of **AI-powered semantic search**, inspired by vector database concepts using Endee.

---

##  Features
-  Keyword-based resume search
-  Semantic-like matching (skills-based filtering)
-  Domain filtering (Engineering, Medical, Teaching, Business)
-  Highlighted search results
-  Result count display
-  Modern UI with animations and glassmorphism
-  Fast backend using Spring Boot

---

##  System Design

### Frontend:
- HTML, CSS, JavaScript
- Responsive UI with animations

### Backend:
- Java + Spring Boot
- REST API for searching resumes

### Data Handling:
- Resume data stored as JSON / in-memory list
- Filtered using search query + domain

---

##  Use of Endee (Vector DB Concept)

Although this project uses a simplified approach, it is designed based on **vector database principles**:

- Data can be converted into embeddings
- Queries can be matched using similarity search
- Endee can be integrated to replace keyword matching with semantic search

 This makes the system scalable for real AI applications like:
- Resume screening
- Recommendation systems
- RAG (Retrieval-Augmented Generation)

---

##  API Endpoint
