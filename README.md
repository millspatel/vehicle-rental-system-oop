# Vehicle Rental System (Java, OOP)

A console app where a customer picks a vehicle, rents it for some days, sees the bill, and returns it. Written in plain Java to show the core OOP concepts.

## OOP concepts used

| Concept | Where |
|---|---|
| **Class and object** | `Vehicle`, `Customer`, `Rental`, `RentalShop` |
| **Encapsulation** | `Vehicle` keeps `pricePerDay` and `isAvailable` private; `setPricePerDay()` rejects negative prices, `Customer` checks the phone number |
| **Inheritance** | `Car`, `Bike` and `Truck` extend `Vehicle` |
| **Abstraction** | `Vehicle` is an abstract class with the abstract method `calculateRent(int days)` |
| **Polymorphism (overriding)** | Each subclass calculates rent its own way (see the table below) |
| **Polymorphism (overloading)** | `calculateRent(int days)` and `calculateRent(int days, boolean withDriver)` |
| **Interface** | `Insurable` with `getInsuranceCost()`: `Car` and `Truck` implement it, `Bike` does not |
| **Constructors and `super`** | Every subclass constructor calls `super(id, model, pricePerDay)` |
| **`static`** | `Rental.nextId` is a shared counter that gives each rental its ID (1001, 1002, ...) |
| **ArrayList** | `RentalShop` holds one `List<Vehicle>` containing a mix of cars, bikes and trucks |

## Pricing rules

| Vehicle | Rent rule | Insurance (per day) |
|---|---|---|
| Car | price × days + fixed AC charge of Rs 500 | Rs 150 |
| Bike | price × days, 15% off for 7 or more days | none (not `Insurable`) |
| Truck | price × days + 25% heavy-vehicle surcharge | Rs 100 + Rs 50 per ton of capacity |

A driver costs Rs 600 per day extra for any vehicle.

## Menu

```
1. Show available vehicles
2. Rent a vehicle
3. Return a vehicle
4. Show bill
5. Show all rentals
0. Exit
```

## Sample bill

```
--------------------------------------------
  BILL  #1001
--------------------------------------------
  Customer : Ravi Shah (9876543210)
  Vehicle  : Car Maruti Swift (C1)
  Days     : 3   Driver: Yes
--------------------------------------------
  Base (3 x 1800)            Rs    5400.00
  Car extra charge           Rs     500.00
  Driver                     Rs    1800.00
  Insurance                  Rs     450.00
--------------------------------------------
  TOTAL                      Rs    8150.00
--------------------------------------------
```

## Run

Needs JDK 17 or newer.

```bash
javac -d out src/rental/*.java
java -cp out rental.Main
```

## Project structure

```
src/rental/
├── Vehicle.java      abstract base class
├── Car.java          extends Vehicle, implements Insurable
├── Bike.java         extends Vehicle
├── Truck.java        extends Vehicle, implements Insurable
├── Insurable.java    interface
├── Customer.java
├── Rental.java       static ID counter, bill
├── RentalShop.java   List<Vehicle>, rent and return logic
└── Main.java         console menu
```
