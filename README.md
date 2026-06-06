# git-test

Spring Boot project used to demonstrate practical Git workflows and project documentation patterns.

## Project Scope

This repository is a small Spring Boot service for practicing real Git work scenarios:

- Fast-forward merge: `feature/health-api`
- Non-FF merge: `feature/info-api`
- Rebase: `feature/rebase-demo`
- Squash merge: `feature/squash-demo`
- Conflict handling: `feature/config-conflict`
- Cherry-pick: `release/1.0`

It also contains documentation examples for Markdown, README, GitHub Wiki pages, and citation metadata.

## Run Tests

```bash
mvnw.cmd test
```

## Demo APIs

| Endpoint | Source file | Purpose |
|---|---|---|
| `/health` | `HealthController.java` | Health check demo |
| `/info` | `InfoController.java` | Service info demo |
| `/tasks` | `TaskController.java` | Squash merge demo |
| `/rebase-demo` | `RebaseDemoController.java` | Rebase demo |

## Documentation

| File | Purpose |
|---|---|
| `README.md` | Project entry document shown on the GitHub repository homepage |
| `docs/documentation-guide.md` | Markdown, README, GitHub Wiki, and CITATION usage guide |
| `docs/github-wiki-home.md` | Example content for a GitHub Wiki homepage |
| `CITATION.cff` | Citation metadata recognized by GitHub |

## Remote

```bash
git@github.com:justLikeWind007/git-test.git
```
