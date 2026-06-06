# Documentation Guide for git-test

This guide uses the current `git-test` Spring Boot repository to demonstrate four documentation knowledge points:

- Markdown
- Project README
- GitHub Wikis
- CITATION files

## 1. Markdown

Markdown is the text format used by `README.md`, most files under `docs/`, and many GitHub Wiki pages.

### Demo

Create a Markdown file under `docs/`, for example:

```text
docs/git-workflow.md
```

Example content:

````md
# Git Workflow

## Fast-Forward Merge

The `feature/health-api` branch was merged into `main` with fast-forward because `main` had no extra commit at that time.

```bash
git checkout main
git merge feature/health-api
```

## Conflict Handling

The `feature/config-conflict` branch changed `application.yaml`, and `main` changed the same line.
The conflict was resolved by keeping `git-test-main`.
````

### Work Scenarios

- Record Git operation steps used in this repository.
- Write API notes for `HealthController`, `InfoController`, `TaskController`, and `RebaseDemoController`.
- Document troubleshooting steps after a real conflict.
- Keep development notes in a reviewable format that can be committed with code.

### Notes

- Use clear heading levels: `#`, `##`, `###`.
- Use fenced code blocks with language names, such as `bash`, `java`, and `yaml`.
- Keep command examples runnable from the project root.
- Update Markdown docs when related code or branch examples change.

## 2. Project README

`README.md` is the first document shown when someone opens `git@github.com:justLikeWind007/git-test.git` on GitHub.

### Demo

The current README now explains:

- What the project is.
- Which Git demo branches exist.
- How to run tests.
- Which API endpoints are available.
- Which documentation files are included.

Minimal project README structure:

```md
# git-test

## Project Scope

## Run Tests

## Demo APIs

## Documentation

## Remote
```

### Work Scenarios

- Interview project introduction.
- New teammate onboarding.
- Quick lookup for build and test commands.
- Repository homepage summary on GitHub.

### Notes

- Do not put passwords, tokens, private keys, or internal-only credentials in README.
- Keep README focused on project entry information.
- Put long details in `docs/` and link to them from README.
- Make command examples copyable.

## 3. GitHub Wikis

GitHub Wiki is a separate documentation area attached to a repository.
For this project, a Wiki could hold team-level Git learning notes and longer workflow explanations.

### Demo

This repository includes a Wiki homepage example:

```text
docs/github-wiki-home.md
```

If the GitHub Wiki is enabled, the Wiki repository can usually be cloned as:

```bash
git clone git@github.com:justLikeWind007/git-test.wiki.git
```

Then copy the sample page content into:

```text
Home.md
```

### Work Scenarios

- Team Git workflow handbook.
- Release process notes.
- FAQ for branch conflicts and cherry-pick.
- Long-form learning material that does not need to be versioned with code changes.

### Notes

- A GitHub Wiki is separate from the main repository.
- Wiki pages can drift away from code if nobody maintains them.
- Keep version-sensitive docs in the main repository under `docs/`.
- Use Wiki for team knowledge, FAQ, and process notes.

## 4. CITATION Files

`CITATION.cff` tells GitHub and other tools how this project should be cited.
It is useful when the repository is used as open-source software, research code, teaching material, or a demo project.

### Demo

This repository now contains:

```text
CITATION.cff
```

Example fields:

```yaml
cff-version: 1.2.0
title: git-test
type: software
repository-code: "https://github.com/justLikeWind007/git-test"
version: "0.0.1-SNAPSHOT"
```

### Work Scenarios

- Academic project code.
- Open-source library or tool.
- Training repository used by students or interview candidates.
- Demo repository that should have a stable citation format.

### Notes

- `CITATION.cff` does not replace `LICENSE`.
- Keep author, repository, version, and release date accurate.
- If this becomes a formal release project, update the version and add a GitHub Release.
- For normal internal business projects, `CITATION.cff` is usually optional.

## Practical Choice for This Project

| Need | Recommended place |
|---|---|
| First page shown on GitHub | `README.md` |
| Detailed Git and documentation notes | `docs/*.md` |
| Team FAQ and process handbook | GitHub Wiki |
| Citation metadata | `CITATION.cff` |
