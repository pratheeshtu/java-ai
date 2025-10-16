# LangChain4j + Spring Boot RAG Integration with MySQL

This project demonstrates how to integrate **LangChain4j**, a Java library for building LLM-powered applications, with **Spring Boot** to create intelligent REST APIs and backend services.

Unlike traditional setups that rely on vector databases, this sample project uses **MySQL** as a document store for raw content. The workflow is as follows:

1. Store raw text or documents in MySQL.
2. Use **Retrieval-Augmented Generation (RAG)** to build context from the stored documents.
3. Forward the generated context and user queries to a **Hugging Face-hosted inference endpoint** for the **DeepSeek model**.

> **Note:** This implementation does **not require downloading model weights**, as it leverages hosted inference for RAG execution.

---

## Features

- Spring Boot REST API for querying documents.
- LangChain4j integration for RAG-based LLM workflows.
- MySQL as the raw content store.
- Hugging Face inference integration with DeepSeek.
- Lightweight setup without the need to manage model weights locally.

---

## Architecture Overview

-ToDo
