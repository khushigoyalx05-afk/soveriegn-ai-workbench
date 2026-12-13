# Sovereign AI Workbench

### A Privacy-First, Locally Hosted AI Platform

Sovereign AI Workbench is an AI-powered application designed to bring intelligent conversational AI and document-based knowledge retrieval into a locally controlled environment.

The project focuses on reducing dependency on external AI services by using locally hosted open-weight language models, while providing a foundation for secure, private and extensible AI workflows.

## Key Objectives

- **Data Sovereignty:** Keep AI processing and data under the user's control.
- **Local AI Inference:** Run open-weight language models through Ollama.
- **Intelligent Conversations:** Build a conversational AI experience.
- **Document Intelligence:** Enable PDF-based knowledge extraction and retrieval.
- **Extensible Architecture:** Provide a foundation for future agentic AI capabilities.

## Technology Stack

| Component | Technology |
|---|---|
| Backend | Java |
| Framework | Spring Boot 4.1.1 |
| AI Integration | Spring AI |
| Local LLM Runtime | Ollama |
| Database | MySQL |
| ORM | Spring Data JPA / Hibernate |
| Document Processing | Apache PDFBox |
| Build Tool | Maven |
| Vector Database | Qdrant (development environment) |

## Architecture

```text
             User
              |
              v
       AI Application
              |
              v
      Spring Boot Backend
              |
       +------+------+
       |      |      |
       v      v      v
    Spring  MySQL  Document
      AI           Processing
       |
       v
     Ollama
       |
       v
  Local Language Model
```

## Current Development

The repository currently contains the Spring Boot backend foundation.

Implemented technology integrations:
- Spring Boot application foundation.
- Spring AI Ollama integration.
- Spring Data JPA integration.
- MySQL database driver.
- Apache PDFBox document-processing dependency.

Additional capabilities are under development.

## Getting Started

### Prerequisites

- Java 25
- Maven
- MySQL
- Ollama
- Git

### 1. Clone the repository

```bash
git clone https://github.com/khushigoyalx05-afk/soveriegn-ai-workbench.git
cd soveriegn-ai-workbench
```

### 2. Install Ollama

Download Ollama:

https://ollama.com/

Pull the local model:

```bash
ollama pull qwen3:4b
```

Start Ollama and ensure its local API is accessible.

### 3. Configure MySQL

Create a database:

```sql
CREATE DATABASE sovereign_ai;
```

Configure your database credentials and Ollama connection in:

`src/main/resources/application.properties`

Keep credentials outside version control.

### 4. Run the application

Windows:

```bash
mvnw.cmd spring-boot:run
```

Linux/macOS:

```bash
./mvnw spring-boot:run
```

## Project Vision

Sovereign AI Workbench aims to evolve into a comprehensive on-premise AI platform featuring:

- Retrieval-Augmented Generation (RAG).
- Document-aware AI conversations.
- Vector database integration.
- Persistent conversation management.
- Agentic AI workflows.
- Secure, locally controlled AI infrastructure.
- Extensible AI model integration.

## Why Sovereign AI?

Most conventional AI applications depend on cloud-hosted models and external infrastructure.

Sovereign AI Workbench explores an alternative: locally controlled AI infrastructure that gives users greater control over their models, documents and data.

## Author

**Khushi Goyal**

GitHub: https://github.com/khushigoyalx05-afk

---

*Built with Java, Spring Boot and open-source AI technologies.*
