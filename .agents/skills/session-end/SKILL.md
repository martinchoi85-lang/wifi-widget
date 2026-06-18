---
name: session-end
description: Wrap-up protocol to update active state, regenerate structure, and prepare handover package
triggers:
  - command: "/end"
  - intent: "Terminate session or wrap up development"
scope: workspace
requirements:
  - python3
---

# Session Wrap-up Protocol

You are tasked with finalizing the current development session. Execute the following automation and documentation steps without conversational filler.

## Instructions
1. **Automated Structure Update:** Execute the internal python script to refresh the project topology. Run the following command via Bash Tool:
   `python3 .agents/skills/session-end/scripts/generate_structure.py`
2. **Session Summary:** Analyze all modifications, edits, and file creations made during this active session.
3. **State Persistence:** Automatically update or overwrite `ai_docs/active_state.md` with the updated status, completed tasks, and pending TODO items for the next session.
4. **Commit Message Generation:** Generate a concise Git commit message in English adhering strictly to the Conventional Commits standard (e.g., `feat: ...`, `fix: ...`).

## Output Constraints & Formatting
Provide the final output immediately without any conversational intro or filler phrases. You must structure the response exactly as follows so the user can easily copy it to the Supervisor Web Chat:

### 📋 [Handover Packet for Supervisor]
**1. Summary of Changes:**
- [Brief bullet points of what was done]

**2. File Update Confirmation:**
- [X] `ai_docs/structure.md` (Regenerated via script)
- [X] `ai_docs/active_state.md` (State persisted)

**3. Conventional Commit Message:**
```text
<Insert the generated commit message here>
```