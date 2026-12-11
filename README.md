# core-java-order-processing

A simple order processing simulation built with Core Java.

This was my first project after studying object-oriented programming. It began as a rewrite of an older piece of code, a single `main` method with loose variables, conditionals and loops. Later I refactored it again, this time with more advanced OOP concepts: the program still does exactly the same thing, only the design changed. It's kept here as a record of my learning.

No frameworks or external libraries, on purpose.

---

## What it does

Simulates an order being processed: calculates the subtotal, applies premium client discounts, prints the installment breakdown, runs a shipping countdown and updates the stock.

---

## What it demonstrates

- **Value objects:** `Money`, `Percentage` and `Cpf` are immutable and validate themselves. `Money` uses `BigDecimal`, so amounts never suffer from floating point rounding, and installments always add up to the total.
- **Immutability with records:** `Client`, `Product`, `Order`, `PriceBreakdown` and `InstallmentPlan` can't change after they are created.
- **Fail-fast validation:** invalid data, such as a quantity of zero or a CPF with wrong check digits, is rejected the moment an object is created.
- **Strategy pattern:** discount rules live behind the `DiscountPolicy` interface, so a new rule is a new class instead of a new `if`.
- **Dependency inversion:** `OrderProcessor` depends on abstractions and receives its collaborators through the constructor. `Main` is the composition root, the only place where objects are wired together.
- **Single responsibility:** pricing, payment, fulfillment and output each have their own package.
- **Type safety:** the `CustomerTier` enum replaces a boolean flag, and the compiler checks that every tier is handled.
- **Domain exceptions:** `InsufficientStockException` stops an order that can't be fulfilled before anything is printed.

---

## Project structure

```
src/orderprocessing
├── Main.java      composition root
├── domain         Money, Percentage, Cpf, CustomerTier, Client, Product, Order
├── pricing        DiscountPolicy, PremiumDiscountPolicy, PriceBreakdown
├── payment        InstallmentPlan
├── fulfillment    Delivery, Stock, InsufficientStockException
├── checkout       OrderProcessor
└── output         Output, ConsoleOutput
```

---

## Class diagram

![UML class diagram showing the classes and relationships of the project](docs/class-diagram.png)

The editable source is in [`docs/class-diagram.drawio`](docs/class-diagram.drawio) and opens in [draw.io](https://app.diagrams.net). Private helper methods and the package-private `Validation` class are left out to keep it readable.

---

## How to run

Requires JDK 17 or newer. From the project root:

```bash
javac -d out $(find src -name "*.java")
java -cp out orderprocessing.Main
```

On Windows PowerShell, compile with:

```powershell
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
```

With JDK 22 or newer, you can skip the compile step:

```bash
java src/orderprocessing/Main.java
```

---

## Versions

The original version, from before the refactor (back when this repository was called `core-java-ecommerce`), is kept under the tag [`v1.0.0`](https://github.com/willclbsn/core-java-order-processing/tree/v1.0.0).

---

## License

[MIT](LICENSE)
