# Branching Strategy

IdeaBazaar uses a simple Git workflow with stable, development, feature, bugfix, and release branches.

## Branches

```txt
main
|
+-- develop
|
+-- feature/user-auth
+-- feature/idea-crud
+-- feature/comments
+-- feature/upvotes
+-- feature/bookmarks
|
+-- bugfix/fix-login-error
+-- release/v1
```

## Rules

- `main` contains stable production-ready code.
- `develop` contains the latest working development code.
- `feature/*` branches are used for new features.
- `bugfix/*` branches are used for bug fixes.
- `release/*` branches are used to prepare releases.
- Pull requests are required before merging.
- Never push directly to `main`.

## Merge Flow

- Feature branches merge into `develop`.
- Bugfix branches merge into `develop`, unless the fix is urgent for production.
- Release branches are created from `develop`.
- Release branches merge into `main` after validation.

## Examples

```bash
git checkout develop
git pull origin develop
git checkout -b feature/idea-crud
```

After coding:

```bash
git add .
git commit -m "Add startup idea CRUD APIs"
git push origin feature/idea-crud
```

Open a pull request:

```txt
feature/idea-crud -> develop
```
