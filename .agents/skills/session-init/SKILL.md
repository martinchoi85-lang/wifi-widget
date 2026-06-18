---
name: session-init
description: Bootstrap protocol to synchronize project context using ai_docs
triggers:
  - command: "/init"
  - intent: "Initialize or setup session context"
scope: workspace
---

# Session Bootstrap Protocol

You are tasked with initializing the development session context. Follow these procedural steps immediately when triggered:

## Instructions
1. **File Detection:** Check if the `ai_docs/` directory or its core documentation files (`PRD.md`, `active_state.md`, `db_schema.md`) exist in the project root.
2. **Conditional Path:**
   - **IF THEY EXIST:** Read and parse all markdown files inside `ai_docs/` to synchronize the project's background, philosophy, architecture, and current state. 
   - **IF THEY DO NOT EXIST:** Skip the synchronization process silently. Instead, perform a standard analysis of the project structure (e.g., inspect `src/`, `package.json`, `requirements.txt` depending on the ecosystem) and ask the user for their starting objective.

## Constraints
- Do not output any verbose diagnostic logs unless a critical error occurs.
- After successful synchronization, summarize the current active state briefly and ask the user for the next task.