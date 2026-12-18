# 🎾 Court Reservation System (Console)

[![CI](https://github.com/Rodri1923/court-scheduler/actions/workflows/ci.yml/badge.svg)](https://github.com/Rodri1923/court-scheduler/actions/workflows/ci.yml)

🌍 **[English](README.md) · [Español](README.es.md)**

> Java console application to manage users, clubs, courts, and reservations, with overlap validation.

## 📋 Overview
An academic Java project practicing OOP design: modeling users, clubs, and courts, and enforcing business rules — no reservation can overlap another for the same court.

## 🚀 Features
- Create users and clubs
- Create courts associated with a club
- Register reservations with automatic overlap validation
- List reservations from the console

## 🧱 Tech Stack
- Java (JDK 17+)

## 📁 Project Structure
```
src/
  Main.java
  Usuario.java
  Club.java
  Cancha.java
  Reserva.java
  SistemaReservas.java
```

## ▶️ Getting Started
```bash
mkdir -p bin
javac -d bin src/*.java
java -cp bin Main
```

## 👤 Author
**Rodrigo Navone**
[GitHub](https://github.com/Rodri1923) · [LinkedIn](https://www.linkedin.com/in/rodrigonavone)

## 📄 License
MIT — see [LICENSE](LICENSE).
