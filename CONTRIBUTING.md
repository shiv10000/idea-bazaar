# Contributing to IdeaBazaar

Thanks for your interest in contributing to IdeaBazaar.

## Getting Started

```bash
git clone https://github.com/your-username/idea-bazaar.git
cd idea-bazaar
git checkout develop
git pull origin develop
```

Create a branch from `develop`:

```bash
git checkout -b feature/your-feature-name
```

## Branch Naming

- Use `feature/*` for new features.
- Use `bugfix/*` for bug fixes.
- Use `release/*` for release preparation.

Examples:

```txt
feature/idea-crud
feature/comments
bugfix/fix-login-error
release/v1
```

## Commit Messages

Use short, clear commit messages that describe the change:

```bash
git commit -m "Add startup idea CRUD APIs"
git commit -m "Fix idea update validation"
```

## Pull Requests

- Open pull requests into `develop` for feature and bugfix work.
- Keep pull requests focused on one topic.
- Include a clear description of what changed.
- Mention any manual testing performed.
- Do not merge directly into `main`.

## Local Checks

Before opening a pull request, run:

```bash
./mvnw test
```

Add or update tests when changing application behavior.
