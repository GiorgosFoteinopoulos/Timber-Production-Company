# Timber Company Management System

A Java OOP project simulating a timber production company's operations, built around clean design patterns and a multi-role interactive CLI.

---

## Project Structure

```
timber/
├── enums/
│   └── JobStatus.java
├── exceptions/
│   ├── CertificationExpiredException.java
│   ├── EmptyRequestException.java
│   ├── InsufficientStockException.java
│   ├── InvalidLoginException.java
│   └── JobNotFoundException.java
├── interfaces/
│   ├── CuttingStrategy.java
│   ├── JobObserver.java
│   └── TransportStrategy.java
└── models/
    ├── Admin.java
    ├── Catalogue.java
    ├── ClearCutting.java
    ├── EngineeredPanel.java
    ├── ForestWorker.java
    ├── Main.java
    ├── Mill.java
    ├── OperationsLogger.java
    ├── OrderLine.java
    ├── ProcessedLumber.java
    ├── ProductionJob.java
    ├── RailTransport.java
    ├── RawLog.java
    ├── SMSNotification.java
    ├── SanitationCutting.java
    ├── SelectiveCutting.java
    ├── TimberCompany.java
    ├── TimberProduct.java
    ├── TruckTransport.java
    ├── User.java
    └── WaterTransport.java
```

---

## Design Patterns Used

| Pattern   | Where Applied                                                                 |
|-----------|-------------------------------------------------------------------------------|
| Strategy  | `CuttingStrategy` → SelectiveCutting, ClearCutting, SanitationCutting        |
| Strategy  | `TransportStrategy` → TruckTransport, RailTransport, WaterTransport           |
| Observer  | `JobObserver` → SMSNotification, OperationsLogger                             |
| Facade    | `TimberCompany` centralises all operations                                    |
| Template  | `User` and `TimberProduct` define abstract contracts for subclasses           |

---

## Roles

### ForestWorker
- Searches products across all mill catalogues
- Builds a request list (with quantity merging for duplicate products)
- Places production jobs by choosing a cutting method and transport method
- Tracks full job history and can manually advance job status

### Mill
- Owns a `Catalogue` of timber products
- Can list new products of any type: `RawLog`, `ProcessedLumber`, `EngineeredPanel`
- Can remove products from the catalogue

### Admin
- Views all production jobs across the system
- Can cancel or dispatch any job
- Generates a system-wide report (totals, revenue, user count)
- Views the full operations log

---

## Product Types

| Type              | Extra Fields                                          |
|-------------------|-------------------------------------------------------|
| `RawLog`          | length (m), diameter (cm), harvest zone, volume (m³)  |
| `ProcessedLumber` | dimensions, finish, kiln-dried flag                   |
| `EngineeredPanel` | layer count, bond type, thickness (mm)                |

All products share: `productId`, `name`, `pricePerUnit`, `stockQuantity`, `woodSpecies`, `certificationCode`.

---

## Cutting Strategies

| Strategy           | Pricing Formula                        |
|--------------------|----------------------------------------|
| Selective Cutting  | 15% of total product cost              |
| Clear Cutting      | €50 per order line + €5 per unit       |
| Sanitation Cutting | €20 per unit, minimum €100            |

## Transport Strategies

| Strategy         | Pricing Formula                              |
|------------------|----------------------------------------------|
| Truck Transport  | €8 per unit                                  |
| Rail Transport   | €200 flat fee + €3 per unit                  |
| Water Transport  | 5% of total product cost, minimum €150       |

---

## Job Lifecycle

```
PENDING → HARVESTING → PROCESSING → QUALITY_CHECK → DISPATCHED → DELIVERED
                                                                       ↑
                              CANCELLED ←─────────────────────────────┘
                              (from any state except DELIVERED)
```

- Status transitions trigger `notifyObservers()` automatically
- Each status change is logged by `OperationsLogger` and sends an `SMSNotification`

---

## Job Cost Breakdown

```
Total Cost = Product Cost + Cutting Cost + Transport Cost
```

Each `ProductionJob` receipt displays the three components separately before the final total.

---

## Sample Data (loaded on startup)

### Mills
| Username    | Mill Name        | Location     |
|-------------|------------------|--------------|
| `northmill` | North Mill Co.   | Thessaloniki |
| `southmill` | South Mill Ltd.  | Kalamata     |

### ForestWorkers
| Username | Full Name           | Crew    |
|----------|---------------------|---------|
| `nikos`  | Nikos Papadopoulos  | CREW-A1 |
| `maria`  | Maria Georgiou      | CREW-B2 |

### Admin
| Username | Password   |
|----------|------------|
| `admin`  | `admin123` |

### Products (preloaded)
| Name                    | Type              | Price   | Mill       |
|-------------------------|-------------------|---------|------------|
| Oak Raw Log – Premium   | RawLog            | €320.00 | North Mill |
| Scots Pine Log          | RawLog            | €180.00 | North Mill |
| Oak Structural Plank    | ProcessedLumber   | €85.00  | North Mill |
| Pine Roof Beam          | ProcessedLumber   | €60.00  | South Mill |
| Birch Plywood Sheet     | EngineeredPanel   | €45.00  | South Mill |
| LVL Laminated Beam      | EngineeredPanel   | €210.00 | South Mill |

---

## How to Run

**Compile** (from the project root):
```bash
javac -d out enums/*.java exceptions/*.java interfaces/*.java models/*.java
```

**Run:**
```bash
java -cp out models.Main
```

**Default credentials to test all roles:**
```
ForestWorker → username: nikos      password: pass789
Mill         → username: northmill  password: pass123
Admin        → username: admin      password: admin123
```

created by George Foteinopoulos. Athens 2026.