# Vending Machine - Low-Level Design (LLD) Implementation

## Overview
This project is a low-level design (LLD) implementation of a **Vending Machine** in Java, demonstrating the use of object-oriented programming (OOP) principles and design patterns. The vending machine simulates real-world behavior, allowing users to select products, insert payments (coins and notes), dispense products, and receive change. The design is modular, extensible, and follows the **State Design Pattern** to manage the machine’s behavior based on its current state.

---

## Features
- **Product Selection**: Users can select a product from the inventory if it’s available.
- **Payment Handling**: Supports multiple payment methods (coins and notes) with denominations like `PENNY`, `QUARTER`, `ONE`, `FIVE`, etc.
- **State Management**: Uses the State pattern to manage different states of the vending machine (`Idle`, `Ready`, `Dispense`).
- **Inventory Management**: Tracks product stock and updates it after dispensing.
- **Change Calculation**: Returns change to the user if they overpay for a product.
- **Error Handling**: Prevents invalid actions (e.g., inserting money before selecting a product) with appropriate messages.
- **Singleton Pattern**: Ensures only one instance of the vending machine exists.

---

## Design Patterns Used
1. **State Pattern**:
   - Manages the vending machine’s behavior based on its current state (`IdleState`, `ReadyState`, `DispenseState`).
   - Each state defines what actions are allowed (e.g., you can’t insert money in `IdleState` without selecting a product).
   - Makes the system modular and easy to extend (e.g., adding a new state like `OutOfStockState`).

2. **Singleton Pattern**:
   - Ensures there’s only one instance of the `VendingMachine` class, mimicking a real-world vending machine.
   - Implemented using a private constructor and a static `getInstance()` method.

---

## Project Structure
The project is organized under the `vendingMachine` package. Below is the structure of the key files:

```
vendingMachine/
├── Coin.java               # Enum for coin denominations (PENNY, NICKEL, DIME, QUARTER)
├── Note.java               # Enum for note denominations (ONE, FIVE, TEN, TWENTY)
├── Product.java            # Represents a product with name and price
├── Inventory.java          # Manages the stock of products
├── VendingMachineState.java # Interface for state pattern
├── IdleState.java          # State: Waiting for product selection
├── ReadyState.java         # State: Waiting for payment after product selection
├── DispenseState.java      # State: Dispensing product and returning change
├── VendingMachine.java     # Main class managing the vending machine
└── VendingMachineDemo.java # Demo class to showcase usage
```

---

## Prerequisites
- **Java**: JDK 8 or higher.
- **IDE**: Any Java IDE (e.g., IntelliJ IDEA, Eclipse) or a simple text editor with a Java compiler.
- **Build Tool (Optional)**: Maven or Gradle can be used to manage dependencies, though this project has no external dependencies.

---

## Setup Instructions
1. **Clone the Repository** (if applicable):
   ```bash
   git clone https://github.com/ashishps1/awesome-low-level-design.git
   cd awesome-low-level-design/solutions/java/src/vendingmachine
   ```

2. **Compile the Code**:
   - If using an IDE, import the project and let the IDE handle compilation.
   - If using the command line, compile all `.java` files:
     ```bash
     javac vendingMachine/*.java
     ```

3. **Run the Demo**:
   - Run the `VendingMachineDemo` class:
     ```bash
     java vendingMachine.VendingMachineDemo
     ```

---

## Usage
The `VendingMachineDemo` class provides an example of how to use the vending machine. Below is a breakdown of the demo and its output.

### Demo Code
```java
package vendingMachine;

public class VendingMachineDemo {
    public static void main(String[] args) {
        VendingMachine vendingMachine = VendingMachine.getInstance();

        Product coke = new Product("Coke", 1.5);
        vendingMachine.getInventory().addProduct(coke, 5);

        vendingMachine.selectProduct(coke);
        vendingMachine.insertCoin(Coin.QUARTER);
        vendingMachine.insertCoin(Coin.QUARTER);
        vendingMachine.insertNote(Note.ONE);
        vendingMachine.dispenseProduct();

        vendingMachine.insertCoin(Coin.DIME); // Should fail - no product selected
    }
}
```

### Expected Output
```
Product selected: Coke
Coin inserted: 0.25
Insufficient payment. Please insert 1.25 more.
Coin inserted: 0.25
Insufficient payment. Please insert 1.0 more.
Note inserted: 1.0
Product dispensed: Coke
select product first
```

### Explanation of the Demo
1. **Initialization**:
   - Creates a `VendingMachine` instance using the Singleton pattern.
   - Adds 5 Cokes (price $1.50 each) to the inventory.

2. **Product Selection**:
   - Selects a Coke, transitioning the machine from `IdleState` to `ReadyState`.

3. **Payment**:
   - Inserts two quarters ($0.25 each) and one $1.00 note, totaling $1.50.
   - The `ReadyState` checks if the payment is sufficient and transitions to `DispenseState` when the total reaches $1.50.

4. **Dispensing**:
   - Dispenses the Coke and returns to `IdleState`.
   - No change is returned because the payment exactly matches the price.

5. **Invalid Action**:
   - Tries to insert a dime after dispensing, which fails because the machine is back in `IdleState` and no product is selected.

---

## How It Works
The vending machine operates using the **State Design Pattern**, which defines three states:

1. **IdleState**:
   - The initial state, waiting for the user to select a product.
   - Allowed: `selectProduct()`.
   - Not Allowed: `insertCoin()`, `insertNote()`, `dispenseProduct()` (prints "select product first").

2. **ReadyState**:
   - The machine has a selected product and is waiting for payment.
   - Allowed: `insertCoin()`, `insertNote()`.
   - Not Allowed: `selectProduct()` (prints "Product already selected"), `dispenseProduct()` (prints "Please make payment first").
   - Transitions to `DispenseState` when payment is sufficient.

3. **DispenseState**:
   - Dispenses the product, returns change (if any), and resets the machine to `IdleState`.
   - Allowed: `dispenseProduct()`.
   - Not Allowed: `selectProduct()`, `insertCoin()`, `insertNote()` (prints "Product is being dispensed").

### Workflow
1. **Start**: The machine starts in `IdleState`.
2. **Select Product**: User selects a product → transitions to `ReadyState`.
3. **Insert Payment**: User inserts coins/notes → if payment is sufficient, transitions to `DispenseState`.
4. **Dispense Product**: Dispenses the product, returns change, and resets to `IdleState`.

---

## Key Classes and Their Roles
- **`Product`**: Represents a product with a name and price.
- **`Coin` and `Note`**: Enums for payment denominations (e.g., `Coin.QUARTER` = $0.25, `Note.ONE` = $1.00).
- **`Inventory`**: Manages product stock (add products, check availability, dispense products).
- **`VendingMachineState`**: Interface defining state methods (`selectProduct()`, `insertCoin()`, `insertNote()`, `dispenseProduct()`).
- **`IdleState`, `ReadyState`, `DispenseState`**: Concrete state implementations.
- **`VendingMachine`**: The main class that coordinates the state machine, inventory, and payment.
- **`VendingMachineDemo`**: A demo to showcase the vending machine’s functionality.

---

## Extending the Project
Here are some ideas to enhance the vending machine:

1. **Add a Cancel Transaction Feature**:
   - Allow users to cancel a transaction in `ReadyState` and return their money.
   - Example: Add a `cancelTransaction()` method to `VendingMachine` and implement it in `ReadyState`.

2. **Handle Floating-Point Precision**:
   - Use `BigDecimal` instead of `double` for monetary calculations to avoid floating-point precision issues.

3. **Add a Timeout Mechanism**:
   - If the user doesn’t complete payment within a certain time, cancel the transaction and return the money (requires threading).

4. **Support Multiple Products**:
   - Add more products to the inventory and allow users to select from a list (e.g., via a product code).

5. **Add a Display**:
   - Simulate a display that shows the current state, selected product, total payment, and remaining amount needed.

---

## Known Issues and Limitations
- **Floating-Point Precision**: Using `double` for monetary values can lead to precision issues (e.g., `1.50 - 1.50` might not be exactly 0). Consider using `BigDecimal` for production code.
- **No Timeout**: The machine waits indefinitely for payment in `ReadyState`. A real vending machine would cancel the transaction after a timeout.
- **No Currency Validation**: The machine accepts any coin/note denomination, even if it can’t return change for large overpayments (e.g., paying $20 for a $1.50 product).

---
