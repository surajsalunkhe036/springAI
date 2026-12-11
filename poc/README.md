# Spring AI POC

A proof-of-concept Spring Boot application demonstrating local LLM integration with **Ollama**, **Model Context Protocol (MCP)** tool calling against GitHub, and **Prompt Stuffing** patterns using Spring AI.

---

## Tech Stack & Versions

| Component | Technology / Version | Notes |
| :--- | :--- | :--- |
| **Language** | Java `21` | Configured in `pom.xml` |
| **Framework** | Spring Boot `4.2.0` | `spring-boot-starter-parent`(Spring AI Bill of Materials) |
| **AI Framework** | Spring AI `2.1.0` | `spring-ai-bom` |
| **LLM Runtime** | Ollama (`ollama/ollama:latest`) | Managed via `compose.yaml` & `spring-boot-docker-compose` |
| **Chat Model** | `qwen2.5:7b` | `temperature: 0.0`, `num-ctx: 16384`, `init.pull-model-strategy: when_missing` |
| **Tool Integration** | Spring AI MCP Client (`spring-ai-starter-mcp-client`) | Stdio transport launching `ghcr.io/github/github-mcp-server` |
| **API Docs** | `springdoc-openapi-starter-webmvc-ui` `3.2.1` | Swagger UI available when running |
| **Code Formatting** | `spotless-maven-plugin` `3.1.0` | Google Java Format `1.28.0` |
| **Vector DB (Compose)** | Qdrant (`qdrant/qdrant:latest`) | Defined in `compose.yaml` (Qdrant/RAG dependencies in `pom.xml` are currently commented out) |

---

## Implemented Examples & Endpoints

### 1. Chat with GitHub MCP Tools (`AiController`)
- **Endpoint:** `GET /chat?message=<your-prompt>`
- **Files:**
  - `src/main/java/com/spring/ai/poc/controller/AiController.java`
  - `src/main/java/com/spring/ai/poc/config/ChatClientConfig.java` (`@Bean("testChat")`)
  - `src/main/resources/mcp-servers.json`
- **How it works:**
  - Spring AI's MCP stdio client starts the `ghcr.io/github/github-mcp-server` Docker container using `classpath:mcp-servers.json` and exposes its tools via `ToolCallbackProvider`.
  - `ChatClientConfig` registers the MCP tools and `SimpleLoggerAdvisor` on the `testChat` `ChatClient` bean (with `spring.ai.chat.client.tool-calling.enabled=true`).
  - `GITHUB_TOOLSETS` is scoped to `repos,context` so the prompt stays compact and tool schemas are not truncated by Ollama.
  - The system prompt instructs `qwen2.5:7b` to always invoke GitHub MCP tools (e.g., `get_me` to resolve the authenticated GitHub login, then `search_repositories` with `user:<login>`).
- **Example request:**
  ```bash
  curl -G "http://localhost:8080/chat" --data-urlencode "message=give me list of repositories"
  ```

### 2. Prompt Stuffing — Inline Prompt (`PromptStuffingController`)
- **Endpoint:** `POST /prompt-stuffing`
- **Files:**
  - `src/main/java/com/spring/ai/poc/controller/PromptStuffingController.java`
  - `src/main/java/com/spring/ai/poc/service/PromptStuffingService.java`
  - `src/main/java/com/spring/ai/poc/config/ChatClientConfig.java` (`@Bean("promptChat")`)
- **How it works:**
  - Uses the plain `promptChat` `ChatClient` (without MCP tools) and injects a supplied `document` and `question` into the user prompt, instructing the model to answer only from the provided document or reply `"I don't know"`.
- **Example request:**
  ```bash
  curl -X POST "http://localhost:8080/prompt-stuffing" \
    -H "Content-Type: application/json" \
    -d '{"document":"Spring AI 2.1.0 supports Ollama and MCP.","question":"Which Spring AI version is mentioned?"}'
  ```

### 3. Prompt Stuffing — StringTemplate `.st` File (`PromptStuffingController`)
- **Endpoint:** `POST /prompt-stuffing/stfile`
- **Files:**
  - `src/main/java/com/spring/ai/poc/controller/PromptStuffingController.java`
  - `src/main/java/com/spring/ai/poc/service/PromptStuffingService.java`
  - `src/main/resources/templates/prompts/prompt-stuffing.st`
- **How it works:**
  - Loads `classpath:templates/prompts/prompt-stuffing.st` with Spring AI's `PromptTemplate`, binding `$document$` and `$question$` variables before calling the model.
- **Example request:**
  ```bash
  curl -X POST "http://localhost:8080/prompt-stuffing/stfile" \
    -H "Content-Type: application/json" \
    -d '{"document":"The POC uses qwen2.5:7b on Ollama.","question":"Which model is used?"}'
  ```

---

## Configuration & Setup

### 1. Prerequisites
- Java `21`
- Docker (used both for `compose.yaml` services and for running `ghcr.io/github/github-mcp-server`)

### 2. Configure your GitHub Personal Access Token
Update `GITHUB_PERSONAL_ACCESS_TOKEN` in `src/main/resources/mcp-servers.json` with a valid GitHub PAT before testing `/chat`:

```json
{
  "mcpServers": {
    "github": {
      "command": "docker",
      "args": [
        "run",
        "-i",
        "--rm",
        "-e",
        "GITHUB_PERSONAL_ACCESS_TOKEN",
        "-e",
        "GITHUB_TOOLSETS",
        "ghcr.io/github/github-mcp-server"
      ],
      "env": {
        "GITHUB_PERSONAL_ACCESS_TOKEN": "<your-github-pat>",
        "GITHUB_TOOLSETS": "repos,context"
      }
    }
  }
}
```

### 3. Automatic Ollama & Model Provisioning
- `compose.yaml` starts `ollama/ollama:latest` with `OLLAMA_CONTEXT_LENGTH=16384` and automatically runs `ollama pull qwen2.5:7b` if the model is not already present in `ollama_data`.
- `src/main/resources/application.yaml` also configures `spring.ai.ollama.init.pull-model-strategy: when_missing` with `timeout: 30m`, so Spring Boot waits for a first-time model pull on a new machine.

### 4. Build, Format Check & Run

```bash
# Check formatting (Spotless / Google Java Format) and compile
./mvnw compile spotless:check

# Auto-format Java sources if needed
./mvnw spotless:apply

# Run the application (spring-boot-docker-compose starts compose.yaml automatically)
./mvnw spring-boot:run
```

Once started:
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- Actuator: `http://localhost:8080/actuator`
