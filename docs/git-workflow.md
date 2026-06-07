# Git Workflow

This document describes the day-to-day Git workflow for IdeaBazaar contributors.

## Clone the Repository

```bash
git clone https://github.com/your-username/idea-bazaar.git
cd idea-bazaar
```

## Start from Develop

```bash
git checkout develop
git pull origin develop
```

## Create a Feature Branch

```bash
git checkout -b feature/idea-crud
```

Use descriptive branch names:

```txt
feature/project-setup
feature/user-auth
feature/comments
bugfix/fix-login-error
```

## Commit Changes

```bash
git status
git add .
git commit -m "Add startup idea CRUD APIs"
```

## Push the Branch

```bash
git push origin feature/idea-crud
```

## Open a Pull Request

Create a pull request from your branch into `develop`:

```txt
feature/idea-crud -> develop
```

## Keep Your Branch Updated

```bash
git checkout develop
git pull origin develop
git checkout feature/idea-crud
git merge develop
```

Resolve conflicts locally, run tests, then push the updated branch.

## Before Requesting Review

Run:

```bash
./mvnw test
```

Make sure the pull request description includes:

- What changed
- Why it changed
- How it was tested
