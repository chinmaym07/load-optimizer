
# SmartLoad Optimization API


High-performance truck load optimization service using bitmask dynamic programming.

## How to run
```bash
git clone git@github.com:chinmaym07/load-optimizer.git
cd load-optimizer
docker-compose up --build -d
```
---

## 🚚 Problem Summary

Given:
- A truck with weight & volume limits
- Up to 22 compatible freight orders

The service selects the **optimal combination of orders** that:
- Maximizes total payout (integer cents only)
- Respects truck weight and volume limits
- Enforces route, time-window, and hazmat compatibility
- Returns utilization percentages

---

## 🛠 Tech Stack

- Java 17
- Spring Boot
- Gradle
- JUnit 5
- Docker

---

## ⚙️ Build & Run (Local)

### Build with Gradle
```bash
./gradlew clean build
```
## Run locally
```bash
./gradlew bootRun
```

## 🐳 Build & Run with Docker

### Build Docker Image
```bash
docker build -t load-optimizer .
```

### Run container
```bash
docker run -p 8080:8080 load-optimizer
```
