# git-test Wiki Home

This page is a sample GitHub Wiki homepage for `git-test`.

## Repository

```text
git@github.com:justLikeWind007/git-test.git
```

## Purpose

`git-test` is a Spring Boot project used to practice practical Git workflows:

- Fast-forward merge
- Non-FF merge
- Rebase
- Squash merge
- Conflict handling
- Cherry-pick

## Main Demo Branches

| Branch | Topic | Work scenario |
|---|---|---|
| `feature/health-api` | Fast-forward | Small feature merged when `main` has no extra commits |
| `feature/info-api` | Non-FF | Feature merged with a merge commit to preserve branch history |
| `feature/rebase-demo` | Rebase | Feature branch replayed after latest `main` |
| `feature/squash-demo` | Squash | Multiple small commits compressed into one mainline commit |
| `feature/config-conflict` | Conflict handling | Same config line changed by `main` and a feature branch |
| `release/1.0` | Cherry-pick | Release branch receives only one hotfix commit |

## Common Commands

```bash
git fetch origin
git checkout main
git pull
mvnw.cmd test
```

## Documentation Map

| Document | Description |
|---|---|
| `README.md` | Project entry document |
| `docs/documentation-guide.md` | Documentation knowledge point guide |
| `CITATION.cff` | Citation metadata |

## Maintenance Notes

- Keep Wiki pages short enough for quick lookup.
- Move version-sensitive content into the main repository under `docs/`.
- Update branch examples after changing or deleting demo branches.
