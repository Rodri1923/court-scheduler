# 🎾 Sistema de Reservas de Canchas (Consola)

[![CI](https://github.com/Rodri1923/court-scheduler/actions/workflows/ci.yml/badge.svg)](https://github.com/Rodri1923/court-scheduler/actions/workflows/ci.yml)

🌍 **[English](README.md) · [Español](README.es.md)**

> Aplicación de consola en Java para gestionar usuarios, clubes, canchas y reservas, con validación de solapamientos.

## 📋 Descripción
Proyecto académico en Java para practicar diseño OOP: modelar usuarios, clubes y canchas, y aplicar reglas de negocio — ninguna reserva puede solaparse con otra en la misma cancha.

## 🚀 Funcionalidades
- Crear usuarios y clubes
- Crear canchas asociadas a un club
- Registrar reservas con validación automática de solapamientos
- Listar reservas desde la consola

## 🧱 Stack técnico
- Java (JDK 17+)

## 📁 Estructura del proyecto
```
src/
  Main.java
  Usuario.java
  Club.java
  Cancha.java
  Reserva.java
  SistemaReservas.java
```

## ▶️ Cómo ejecutar
```bash
mkdir -p bin
javac -d bin src/*.java
java -cp bin Main
```

## 👤 Autor
**Rodrigo Navone**
[GitHub](https://github.com/Rodri1923) · [LinkedIn](https://www.linkedin.com/in/rodrigonavone)

## 📄 Licencia
MIT — ver [LICENSE](LICENSE).
