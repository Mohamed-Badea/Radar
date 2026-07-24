# Radar - Automated Traffic Fine System

An extensible Object-Oriented Java system designed to process physical radar observations, detect traffic violations based on customizable rules, and calculate fine summaries for vehicles.

---

## Key Features

* **Dynamic Rule Checking:** Easily add or modify traffic rules (speed limits, seatbelt enforcement) without altering the main radar logic.
* **Violation & Fine Aggregation:** Computes itemized fines for each observation and tracks individual rule violation statistics

---

## Design & Architecture

The system uses the **Strategy Pattern** for rule enforcement

### Core Components
* **`Observation`**: Represents raw radar telemetry (Plate Number, Timestamp, Car Type, Speed, Seatbelt Status).
* **`IRule`**: Interface for defining traffic rules.
* **`SpeedLimitRule` / `SeatbeltRule`**: Concrete implementations enforcing vehicle-specific speed limits and seatbelt compliance.
* **`Violation` & `Fine`**: Models individual infractions and total penalty summaries per vehicle.
* **`Radar`**: Central engine that evaluates observations against active rules, issues fines, and tracks overall metrics.

---

## Default Traffic Rules

| Rule | Vehicle Type | Limit / Condition | Fee |
| :--- | :--- | :--- | :--- |
| **Truck Speed Limit** | `TRUCK` | Max 60 km/h | 300 EGP |
| **Private Car Speed Limit** | `PRIVATE` | Max 80 km/h | 300 EGP |
| **Seatbelt Compliance** | All Vehicles | Must be fastened | 100 EGP |

---
