# Vision RAG

A Spring Boot application that implements Vision-based Retrieval Augmented Generation (RAG) using Ollama and Spring AI.

## Overview

This project provides a command-line chatbot that can analyze images using vision models and answer questions about them. It's designed to work with local Ollama instances, making it easy to run locally without cloud dependencies.

## Features

- **Vision-based Question Answering**: Analyze images and answer questions about them
- **Local Model Support**: Uses Ollama with the `qwen3-vl:4b` model for vision understanding
- **Spring Boot Integration**: Built on Spring Boot 3.3.0 with Spring AI
- **Easy Setup**: Simple configuration and command-line interface

## Requirements

- Java 17 or later
- Maven 3.6+
- Ollama (with `qwen3-vl:4b` model installed and running)

## Getting Started

### 1. Start Ollama

Make sure Ollama is running and the vision model is available:

```bash
ollama pull qwen3-vl:4b
ollama serve
```

By default, Ollama runs on `http://localhost:11434`.

### 2. Build the Project

```bash
mvn clean install
```

### 3. Run the Application

```bash
mvn spring-boot:run
```

The application will start and prompt you to enter queries.

## Usage

1. Place image files (`.png`, `.jpg`, `.webp`) in the `invoices/` folder
2. Start the application
3. Enter your query when prompted (e.g., "What's in this image?")
4. The application will analyze the first image in the folder and provide an answer
5. Type `exit` to quit

## Configuration

Edit `src/main/resources/application.yml` to configure:

```yaml
spring:
  ai:
    ollama:
      base-url: http://localhost:11434  # Ollama server URL
      chat:
        options:
          model: qwen3-vl:4b  # Model to use
server:
  port: 8090  # Server port
```

## Project Structure

```
.
├── pom.xml                              # Maven configuration
├── LICENSE                              # MIT License
├── README.md                            # This file
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/vision/
│       │       └── Application.java     # Main application class
│       └── resources/
│           └── application.yml          # Application configuration
├── invoices/                            # Place images here
└── .github/
    ├── instructions/                    # Development guidelines
    ├── prompts/                         # AI prompts
    └── skills/                          # Reference materials
```

## Technologies

- **Spring Boot 3.3.0**: Application framework
- **Spring AI 1.0.0-M5**: AI integration library
- **Ollama**: Local LLM and vision model server
- **Maven**: Build automation

## License

MIT License - See LICENSE file for details

Copyright (c) 2026 Here and Now AI
