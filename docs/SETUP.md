# Setup Guide

## 1. Install Java

Install JDK 21 or a compatible JDK and verify:

```powershell
java -version
javac -version
```

## 2. Install PostgreSQL

Install PostgreSQL 14 or compatible and make sure the service is running.

Expected local service during development:

```text
postgresql-x64-14
```

## 3. Configure Database Access

The app currently expects:

```text
jdbc:postgresql://localhost:5432/frutaria_videira_db
user: postgres
password: admin
```

Update `src/META-INF/persistence.xml` if your local PostgreSQL credentials differ.

## 4. Import In Eclipse

Use:

```text
File > Import > Existing Projects into Workspace
```

Select the repository root and finish the import.

## 5. Run The App

Run:

```text
br.com.frutarivideira.view.TelaLogin
```

Or use:

```text
Atlanta Logus.launch
```

## 6. Validate Login

Use the seeded development user:

```text
admin / admin
```

## Troubleshooting

### Password authentication failed for user postgres

Your PostgreSQL password does not match `persistence.xml`. Either update the XML or reset the local PostgreSQL password.

### The cashier screen does not open

Check that the PostgreSQL database contains the expected `caixa`, `status`, `descricaocaixa`, `funcionario` and `usuario` tables.

### Eclipse says project already exists

Remove the project from Eclipse without deleting contents from disk, then import again.
