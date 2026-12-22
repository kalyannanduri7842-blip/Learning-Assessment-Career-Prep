# SkillForge Platform Architecture

```mermaid
flowchart LR
    SPA["React 18 + TypeScript + MUI + Redux Toolkit (:5188)"] -->|"/api/v1 REST + Bearer JWT"| SEC["Spring Security + RateLimiter + JwtAuthFilter"]
    SEC --> CTRL["Versioned REST Controllers (/api/v1/*)"]
    CTRL --> SVC["@Transactional Business Services"]
    SVC --> SBX["Isolated CodeExecutionAdapter (No host Runtime.exec)"]
    SVC --> REPO["29 Spring Data JPA Repositories"]
    REPO --> DB[("MySQL 8 / H2 MySQL Mode")]
    SVC --> LED["Unique PointLedger & AuditLog Engine"]
```
