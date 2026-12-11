<img width="1536" height="1024" alt="image" src="https://github.com/user-attachments/assets/f492ee0f-e852-4d9c-8d0c-f2fc7b1219b0" />

# Spring AI – Learning & POC

This repository contains hands-on implementations, experiments, and practical examples of various **Spring AI concepts, integrations, and AI application development patterns**.

The goal is to understand how Large Language Models (LLMs) work with Spring Boot applications and how to build AI-powered solutions using prompts, context management, vector databases, RAG, tool calling, and external integrations.

This repository will evolve as new concepts, implementations, and experiments are added.

---

# Learning Roadmap & Concepts

## 1. Spring AI Fundamentals

Understanding the core components of the Spring AI framework and how they interact with LLMs.

| Concept | Description |
|---|---|
| **Spring AI Framework** | A Spring ecosystem framework that simplifies the integration of AI models into Java and Spring Boot applications. It provides abstractions for chat models, embeddings, vector stores, prompts, and tools. |
| **Chat Model** | Provides a common abstraction for interacting with different AI providers and Large Language Models (LLMs), such as OpenAI and Ollama. It handles communication with the underlying model and returns generated responses. |
| **Chat Client** | A fluent API built on top of the Chat Model. It helps construct prompts, pass user messages, configure advisors, register tools, and retrieve AI-generated responses. |
| **Prompt Engineering** | The process of designing effective instructions and input messages to guide an LLM towards accurate, relevant, and consistent responses. |
| **Prompt Templates** | Reusable prompt structures containing placeholders for dynamic values such as user questions, documents, and contextual information. |
| **Prompt Stuffing** | Injecting external information or documents directly into a prompt so the LLM can generate responses using the provided context. Spring AI supports reusable `.st` template files for maintaining prompt instructions separately from Java code. |
| **Structured Output** | Converting LLM responses into structured formats such as JSON, Java records, or POJOs using output converters and response mapping. This makes AI responses easier to consume in application logic. |

## 2. Conversation Management & Context Handling

Understanding how AI applications maintain conversation history, manage context, and customize the request-response lifecycle.

| Concept | Description |
|---|---|
| **Advisors** | Reusable components that intercept and modify the ChatClient request-response flow. They can add context, modify prompts, retrieve data, manage memory, and process responses. |
| **Chat Memory** | Stores conversation history so the AI application can retain relevant information from previous interactions. |
| **Chat History** | Represents previous user messages and AI responses. It can be used to maintain conversational continuity across multiple requests. |
| **Context Management** | Controls the information passed to an LLM, including conversation history, system instructions, retrieved documents, and user input. |
| **Context Window Management** | Manages the amount of information sent to an LLM within its token limit. Techniques such as summarization, filtering, and truncation help avoid exceeding the model's context window. |

## 3. Embeddings & Vector Databases

Understanding how text is converted into numerical representations and how semantically similar information can be stored and retrieved.

| Concept | Description |
|---|---|
| **Embeddings** | Converts text, documents, or other supported inputs into numerical vector representations. These vectors capture semantic meaning and help identify related information. |
| **Document Processing** | Preparing documents for AI-based retrieval by loading, cleaning, splitting, and enriching content with metadata. |
| **Document Chunking** | Dividing large documents into smaller sections so relevant information can be retrieved without sending the entire document to the LLM. |
| **Vector Database** | Stores vector embeddings along with document content and metadata. It enables efficient similarity searches based on semantic meaning. |
| **Vector Store** | Spring AI abstraction for interacting with different vector database implementations without tightly coupling application code to a particular database. |
| **Similarity Search** | Finds documents whose vector representations are closest to a query vector based on a similarity metric such as cosine similarity or dot product. |
| **Metadata Filtering** | Filters vector search results using additional attributes such as document type, category, source, or creation date. |

## 4. Semantic Search & Advanced Vector Search

Exploring advanced retrieval techniques to improve the relevance and accuracy of information retrieved from vector databases.

| Concept | Description |
|---|---|
| **Semantic Search** | Searches for information based on meaning and context rather than exact keyword matches. It helps find relevant documents even when the query uses different words from the original content. |
| **Query Transformation** | Rewrites, expands, or improves the user's original query before performing vector retrieval. This helps generate more meaningful search queries. |
| **Query Expansion** | Generates alternative search terms or related queries to improve the chances of retrieving relevant information. |
| **Pre-Retrieval Optimization** | Improves the search query before sending it to the vector database. Techniques include query rewriting, query expansion, metadata extraction, and filtering. |
| **Re-ranking** | Reorders retrieved documents based on their relevance to the original question. A re-ranking model can improve the quality of the retrieved context. |
| **Post-Retrieval Optimization** | Processes retrieved documents before sending them to the LLM. Techniques include re-ranking, duplicate removal, relevance filtering, and context compression. |
| **Hybrid Search** | Combines keyword-based search with vector similarity search to improve retrieval accuracy. It can find both exact matches and conceptually related information. |

## 5. Retrieval-Augmented Generation (RAG)

Understanding how external knowledge sources can be combined with LLMs to generate context-aware responses.

| Concept | Description |
|---|---|
| **RAG (Retrieval-Augmented Generation)** | An AI architecture that retrieves relevant information from external knowledge sources and provides it as context to an LLM before generating a response. |
| **RAG Pipeline** | A workflow consisting of document ingestion, chunking, embedding generation, vector storage, similarity retrieval, and response generation. |
| **Context Injection** | Adds retrieved documents or relevant information to the prompt before sending it to the LLM. |
| **Grounded Responses** | Responses generated using retrieved or supplied information rather than relying only on the model's pre-trained knowledge. |
| **RAG Evaluation** | Evaluates retrieval relevance, context quality, and answer accuracy to identify improvements in the RAG pipeline. |

## 6. Function Calling, Tool Calling & MCP

Understanding how LLMs interact with external systems and execute operations beyond generating text.

| Concept | Description |
|---|---|
| **Function Calling** | Allows an LLM to identify when a specific application-defined function should be executed and generate the required arguments. The application executes the function and returns its result to the model. |
| **Tool Calling** | Extends the function-calling concept by allowing LLMs to select and invoke registered tools such as Java methods, external APIs, or services. |
| **Tool Call Execution Flow** | The LLM selects a tool and generates its input arguments. The application executes the tool, provides the result back to the LLM, and the model generates the final response. |
| **MCP (Model Context Protocol)** | An open protocol that standardizes how AI applications connect to external tools, resources, and prompts through MCP servers. |
| **MCP Client & Server** | The MCP Client connects to an MCP Server, discovers its available capabilities, and invokes tools or accesses resources exposed by that server. |
| **External API Integration** | Connects AI-powered applications with third-party services and business APIs to retrieve information or perform operations. |
| **Human-in-the-Loop** | Adds human approval or intervention before executing sensitive operations, such as creating records, modifying data, or performing transactions. |

## 7. Advanced AI Capabilities

Exploring additional AI capabilities and techniques for building more flexible applications.

| Concept | Description |
|---|---|
| **Multimodal AI** | Enables AI models to process multiple types of input, such as text, images, audio, and video, depending on model capabilities. |
| **Image Understanding** | Allows supported vision models to analyze images and extract meaningful information from visual content. |
| **Model Selection & Routing** | Selects different AI models based on task requirements, capabilities, cost, latency, or response quality. |
| **Model Evaluation** | Evaluates model responses based on accuracy, relevance, consistency, and other quality metrics. |
| **AI Observability** | Monitors AI application behaviour, including prompts, responses, token consumption, latency, errors, and model performance. |
| **Prompt Versioning** | Maintains different versions of prompts to track changes, compare results, and improve response quality. |

## 8. Architecture Overview

The following diagram represents a high-level architecture of an AI-powered application using Spring AI.

```mermaid
flowchart TD
    A[User Request] --> B[Spring Boot REST Controller]
    B --> C[ChatClient]

    C --> D[Advisors & Context Management]
    D --> E[Prompt Templates & Engineering]
    E --> F[Chat Model / LLM]

    F <--> G[Chat Memory]

    E --> H[RAG Pipeline]
    H --> I[Document Processing]
    I --> J[Embeddings]
    J --> K[Vector Database]
    K --> L[Semantic / Hybrid Search]
    L --> M[Re-ranking & Context Optimization]
    M --> F

    F --> N[Tool Calling]
    N --> O[Java Functions / External APIs]
    N --> P[MCP Client]
    P --> Q[External MCP Servers]
    
    F --> R[Generated Response]
    R --> S[Post Processing]
    S --> T[REST API Response]
```

*Note: This is a conceptual architecture. Individual implementations may use different components and processing flows.*

## 9. Technology Stack

The repository uses or explores the following technologies:

| Technology | Purpose |
|---|---|
| **Java** | Primary programming language. |
| **Spring Boot** | Application development framework. |
| **Spring AI** | Integration of AI models and AI-related capabilities. |
| **Maven** | Dependency management and project build automation. |
| **Ollama** | Running supported LLMs locally. |
| **OpenAI & Other Model Providers** | Experimenting with cloud-hosted AI models. |
| **Vector Databases** | Storing and searching document embeddings. |
| **Docker** | Running local infrastructure and supporting services. |
| **Swagger / OpenAPI** | API documentation and endpoint testing. |
| **GitHub MCP Server** | Exploring GitHub integration through MCP tools. |

## 10. Repository Structure

Implementations are organized by concept, with individual examples and experiments added as the repository evolves.

```text
spring-ai-poc/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/spring/ai/poc/
│   │   │       ├── config/
│   │   │       ├── controller/
│   │   │       ├── service/
│   │   │       └── ...
│   │   └── resources/
│   │       └── templates/
│   │           └── prompts/
│   │               └── *.st
│   └── test/
├── pom.xml
└── README.md
```

## 11. Repository Goals

The primary objectives of this repository are:

- Understand the Spring AI framework and its core abstractions.
- Learn how LLMs integrate with Java and Spring Boot applications.
- Experiment with prompt engineering and context management techniques.
- Implement RAG pipelines using embeddings and vector databases.
- Explore semantic search and advanced retrieval optimization.
- Integrate external tools and services using Function Calling and MCP.
- Experiment with local and cloud-based LLMs.
- Understand AI application architecture, evaluation, and observability.
- Build practical AI-powered applications through hands-on implementations.

---

**Note:** This is an evolving learning and POC repository. New Spring AI concepts, implementations, and experiments will be added over time.
