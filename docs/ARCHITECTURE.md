# Architecture

## Overview

Atlanta Logus is a layered Java Swing application:

```text
View -> Controller -> DAO -> JPA/Hibernate -> PostgreSQL
```

## Source Layout

```text
src/br/com/frutarivideira/controller
src/br/com/frutarivideira/DAO
src/br/com/frutarivideira/model
src/br/com/frutarivideira/view
src/br/com/frutarivideira/viewHelper
src/br/com/frutarivideira/util
src/META-INF/persistence.xml
```

## UI Layer

The UI is implemented in Java Swing.

Important screens:

- `TelaLogin`: authentication entry point.
- `TelaGerente`: manager dashboard.
- `TelaAberturaCaixa`: cashier opening flow.
- `TelaInicial`: POS/cashier screen.
- `TelaPagamento`: payment modal.
- Reporting and search screens under `view/relatorio`.

The shared UI identity is centralized in:

```text
AppInfo.java
UITheme.java
```

## Controller Layer

Controllers are thin wrappers around DAO operations. They keep view classes from directly depending on persistence implementation details.

## DAO Layer

DAO classes create `EntityManager` instances from the shared `EntityManagerFactory` in `DAO.java`.

Recent improvements:

- `EntityManagerFactory` is shared instead of recreated per DAO instance.
- Login and cashier lookup queries use typed/parameterized JPQL where updated.
- Cashier mapping was aligned with the existing PostgreSQL schema.

## Persistence

Persistence is configured through:

```text
src/META-INF/persistence.xml
```

The project currently uses Hibernate's schema update mode:

```xml
<property name="hibernate.hbm2ddl.auto" value="update" />
```

For production, prefer explicit migrations instead of automatic schema updates.

## Known Technical Debt

- Dependencies are bundled as JAR files instead of managed by Maven or Gradle.
- Some DAOs still contain legacy methods that are not part of the current main flow.
- Several screens still use generated Swing `GroupLayout` code and should be gradually simplified.
- Database credentials are stored in `persistence.xml` for local development.
