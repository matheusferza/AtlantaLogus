# Atlanta Logus

Atlanta Logus is a Java desktop point-of-sale and management system for small retail operations. The application is built with Java Swing, Hibernate/JPA and PostgreSQL, and includes flows for login, cashier opening, product sales, inventory, employees and sales reports.

## Product Identity

The app was rebranded from the original Frutaria Videira/Mercados NL identity to **Atlanta Logus**. The current UI uses the Atlanta Logus visual assets under:

```text
src/Imagens/AtlantaLogus
```

The central application metadata lives in:

```text
src/br/com/frutarivideira/util/AppInfo.java
src/br/com/frutarivideira/util/UITheme.java
```

## Main Features

- Manager login with role-based navigation.
- Cashier opening flow with opening balance validation.
- POS screen for product lookup, quantity input, item list and sale totals.
- Payment flow with money, credit card, debit card and PIX options.
- Product and employee registration screens.
- Product search, employee search, inventory control and sales report screens.
- PostgreSQL persistence through Hibernate/JPA.
- Eclipse project files included for direct import.

## Technology Stack

- Java Swing
- Java Persistence API
- Hibernate 5.6
- PostgreSQL
- Eclipse IDE project structure
- Bundled local JAR dependencies in `src/lib`

## Requirements

- JDK 21 or compatible Java runtime
- Eclipse IDE for Java/JEE
- PostgreSQL 14 or compatible
- Git

## Default Local Database Configuration

The current development configuration is stored in:

```text
src/META-INF/persistence.xml
```

Default connection:

```text
Database: frutaria_videira_db
Host: localhost
Port: 5432
User: postgres
Password: admin
```

These credentials are intended for local development only. For production, externalize credentials and avoid committing real database passwords.

## Test Login

The local database used during development contains these test users:

```text
admin / admin
frutariavideira / frutaria
jessica / 123456
```

The `admin` user is linked to a manager profile.

## Running In Eclipse

1. Open Eclipse.
2. Go to `File > Import > Existing Projects into Workspace`.
3. Select this project folder.
4. Open:

```text
src/br/com/frutarivideira/view/TelaLogin.java
```

5. Run as `Java Application`.

You can also use the included launch configuration:

```text
Atlanta Logus.launch
```

## Running From Terminal

From the project root:

```powershell
$cp = @('bin') + (Get-ChildItem -Path src\lib -Filter *.jar | ForEach-Object { $_.FullName })
java -cp ($cp -join ';') br.com.frutarivideira.view.TelaLogin
```

## Compiling From Terminal

```powershell
$cp = (Get-ChildItem -Path src\lib -Filter *.jar | ForEach-Object { $_.FullName }) -join ';'
$sources = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -Xlint:unchecked -encoding UTF-8 -cp "$cp;src" -d bin $sources
```

## Current Project Notes

- This is a legacy Eclipse/Swing application, not yet migrated to Maven or Gradle.
- JARs are intentionally versioned in `src/lib` to preserve a working classpath.
- Generated classes and local Eclipse metadata are ignored.
- The package name still follows the original namespace `br.com.frutarivideira` to avoid a risky broad refactor.

## Recommended Next Steps

- Migrate dependencies to Maven or Gradle.
- Move database credentials to environment variables or a local-only configuration file.
- Add database migration scripts with Flyway or Liquibase.
- Add automated integration tests for login, cashier opening and sale completion.
- Continue UI modernization screen by screen using `UITheme`.
