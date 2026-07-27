# Multi-Currency Wallet

A Java-based terminal application for managing balances in multiple currencies.
Users can create wallets, deposit money, and convert currencies using live exchange rates fetched from the internet.
All data is permanently stored in a MySQL database.

---

## Features

- Create and manage users
- One wallet per user with a unique ID
- Hold balances in multiple currencies simultaneously (EUR, USD, JPY, ...)
- Deposit money and view balances
- Convert currencies automatically — exchange rates are fetched live from [open.er-api.com](https://open.er-api.com)
- All data permanently stored in MySQL
- Transactions are logged
- JUnit tests for core logic (Currency, ExchangeRateService)

---

## Requirements

- Java 11 or higher
- Maven 3.6 or higher
- MySQL 8.0 or higher
- Internet connection (for live exchange rates)

---

## Installation & Setup

### 1. Clone the repository

```bash
git clone https://gitlab.com/it-ausbildung/javaprojekt2026/bo_az.git
cd bo_az/multi-currency-wallet
```

### 2. Set up the database

Start MySQL and create the following tables:

```sql
CREATE DATABASE wallet_db;
USE wallet_db;

CREATE TABLE users (
    id INT PRIMARY KEY,
    name VARCHAR(100)
);

CREATE TABLE wallets (
    id INT PRIMARY KEY,
    user_id INT,
    FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE currency_balances (
    id INT PRIMARY KEY,
    wallet_id INT,
    currency_code VARCHAR(3),
    amount DOUBLE,
    FOREIGN KEY (wallet_id) REFERENCES wallets(id)
);

CREATE TABLE transactions (
    id INT PRIMARY KEY,
    wallet_id INT,
    type VARCHAR(255),
    from_currency VARCHAR(3),
    to_currency VARCHAR(3),
    amount DOUBLE,
    created_at VARCHAR(50),
    FOREIGN KEY (wallet_id) REFERENCES wallets(id)
);
```

### 3. Configure the database connection

Copy the example configuration file and rename it:

```bash
cp src/main/resources/db.properties.example src/main/resources/db.properties
```

Then fill in your MySQL credentials in `db.properties`:

```properties
db.url=jdbc:mysql://localhost:3306/wallet_db
db.user=root
db.password=yourPassword
```

> `db.properties` is listed in `.gitignore` and will not be uploaded to the repository.

### 4. Build the project

```bash
mvn clean install
```

### 5. Run the application

```bash
mvn exec:java -Dexec.mainClass="wallet.app.Main"
```

Or directly in Eclipse: `Main.java` → Run As → Java Application

---

## Usage

After startup the menu appears in the terminal:

```
1 Create user
2 Get user data
3 Add money
4 Show balances
5 Convert currency
0 Exit
command:
```

**Example workflow:**
1. Option `1` → enter name → user and wallet are created
2. Option `3` → enter name, currency (e.g. `EUR`), amount → money is saved
3. Option `4` → enter name → all balances are displayed
4. Option `5` → enter name, source currency, target currency, amount → exchange rate is fetched automatically from the API

---

## Project Structure

```
multi-currency-wallet/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── wallet/
│   │   │       ├── app/          → Main.java (entry point)
│   │   │       ├── database/     → DatabaseConnection.java
│   │   │       ├── model/        → User, Wallet, Currency, CurrencyBalance, Transaction, ExchangeRate
│   │   │       ├── repository/   → UserRepository, WalletRepository, CurrencyBalanceRepository, TransactionRepository
│   │   │       ├── service/      → UserService, WalletService, ExchangeRateService, ExchangeService
│   │   │       └── ui/           → ConsoleMenu.java
│   │   └── resources/
│   │       └── db.properties.example
│   └── test/
│       └── java/wallet/service/
│           └── ExchangeRateServiceTest.java
├── pom.xml
├── ER-Diagramm.drawio
├── Klassendiagramm.drawio
└── README.md
```

---

## Technologies

| Technology | Purpose |
|---|---|
| Java 11+ | Programming language |
| Maven | Build tool & dependency management |
| MySQL 8.0 | Database |
| JDBC | Database connection from Java |
| Jackson | JSON parsing for API response |
| JUnit 5 | Unit tests |
| open.er-api.com | Live exchange rates (REST API) |
| GitLab | Version control |

---

## Running Tests

```bash
mvn test
```

The tests verify:
- `Currency.equals()` — comparison of currency objects
- `ExchangeRateService.getRate()` — live rate fetched from the API

---

## Authors

**Mouamen Boukay** & **Namo Aziz**
FPJ / FIA Java Project 2026 — Stiftung Nikolauspflege