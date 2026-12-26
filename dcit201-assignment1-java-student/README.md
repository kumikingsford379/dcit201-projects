# DCIT 201 Assignment 1 - Object-Oriented Programming in Java

## Student Information
- **Full Name:** Kumi Kingsford
- **Student ID:** 22482205
- **GitHub Repository:** https://github.com/kumikingsford379/assignment1-java-22482205

---

## How to Run Each Question

### Question 1: Encapsulation (Mobile Money Wallet)
```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Question 2: Inheritance (Transport Fares)
```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Question 3: Polymorphism (Staff Payroll)
```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Question 4: Abstraction (Student Notification Service)
```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

---

## Output of Each Question

### Question 1 Output
```
=== MOBILE MONEY WALLET TEST ===

Created two wallets:
Ama Mensah (024****890): GHS 0.00
Kofi Asante (020****567): GHS 0.00

Test 1: Valid deposit of GHS 2000 to Ama's wallet
Result: SUCCESS
Ama Mensah (024****890): GHS 2000.00

Test 2: Invalid deposit of GHS -500 to Ama's wallet
Result: FAILED
Ama Mensah (024****890): GHS 2000.00

Test 3: Withdrawal with wrong PIN
Result: FAILED
Ama Mensah (024****890): GHS 2000.00

Test 4: Successful withdrawal of GHS 300 with correct PIN
Result: SUCCESS
Ama Mensah (024****890): GHS 1700.00

Test 5: Transfer GHS 500 from Ama to Kofi
Result: SUCCESS
Ama: Ama Mensah (024****890): GHS 1200.00
Kofi: Kofi Asante (020****567): GHS 500.00

Test 6: Withdrawal larger than balance (GHS 5000)
Result: FAILED
Ama Mensah (024****890): GHS 1200.00

Test 7: Testing daily limit
Deposited GHS 5000. Balance: 6200.0
Attempting to withdraw GHS 4500 (total withdrawn would be 4800)
Result: FAILED
Ama Mensah (024****890): GHS 6200.00

Test 8: Change PIN from 1234 to 4321
Result: SUCCESS
Testing old PIN (should fail):
Result: FAILED
Testing new PIN (should succeed):
Result: SUCCESS
Ama Mensah (024****890): GHS 6100.00

Test 9: Create wallet with invalid phone number
Caught exception: Phone number must be 10 digits starting with 0

Test 10: Create wallet with invalid PIN
Caught exception: PIN must be exactly 4 digits

=== FINAL WALLET STATE ===
Ama Mensah (024****890): GHS 6100.00 | Transactions: 5
Kofi Asante (020****567): GHS 500.00 | Transactions: 1
```

### Question 2 Output
```
=== TRANSPORT FARES TEST ===

Fare calculation for 20.0 km trip:

Reg: GR-1234-24 | Capacity: 15 | Route: Madina-Accra
Fare: GHS 21.00

Reg: GT-5678-24 | Capacity: 4 | A/C: Yes
Fare: GHS 48.00

Reg: GW-9012-24 | Capacity: 4 | A/C: No
Fare: GHS 38.00

Reg: AS-3456-24 | Capacity: 50 | Company: VIP Jeoun
Fare: GHS 50.00

Reg: BA-7890-24 | Capacity: 45 | Company: VVIP Express | Wi-Fi: Yes
Fare: GHS 82.50
```

### Question 3 Output
```
=== STAFF PAYROLL TEST ===

Employee Details:
======================================================================
ID: SAL001 | Name: Dr. Mensah | Role: Salaried | Pay: GHS 8000.00
ID: HOU001 | Name: Akosua Boateng | Role: Hourly | Pay: GHS 9500.00
ID: COM001 | Name: Kwame Nkrumah | Role: Commission | Pay: GHS 5500.00
ID: INT001 | Name: Esi Quarshie | Role: Intern | Pay: GHS 1200.00
======================================================================

Total Payroll: GHS 24200.00

Bonus Calculations for Akosua Boateng:
Default 10% bonus: GHS 950.00
Custom 15% bonus: GHS 1425.00

Employee Descriptions:
----------------------------------------------------------------------
Dr. Mensah is on a fixed amount
Akosua Boateng worked 180.0 hours
Kwame Nkrumah sold GHS 50000.00 worth of products
Esi Quarshie is on a fixed amount
```

### Question 4 Output
```
=== STUDENT NOTIFICATION SERVICE TEST ===

Sending all notifications:
======================================================================
[SMS] To: 0244567890 | Message: Your exam results are ready. C... | Cost: GHS 0.05
[SMS] To: 0201234567 | Message: Dear student, this is a very l... | Cost: GHS 0.10
[SMS] Failed to send to 123456: Invalid recipient
[Email] To: student@ug.edu.gh | Message: Your course registration has b... | Cost: GHS 0.00
[Email] Failed to send to invalidemail.com: Invalid recipient
[Push] To: tok_abc123xyz456 | Message: New assignment posted in DCIT ... | Cost: GHS 0.00
[Push] Failed to send to tok_abc: Invalid recipient
======================================================================

Total Cost: GHS 0.15

Scheduling notifications for 2027-02-15 10:00 AM:
----------------------------------------------------------------------
SMS to 0244567890 scheduled for 2027-02-15 10:00 AM
SMS to 0201234567 scheduled for 2027-02-15 10:00 AM
Email to student@ug.edu.gh scheduled for 2027-02-15 10:00 AM


Testing direct instantiation of Notification:
If you uncomment the following line, you'll get a compiler error:
// Notification n = new Notification("test", "message");
Error: Notification is abstract; cannot be instantiated
```

---

## Answers to README Questions

### Question 1: Encapsulation

**Why does the class have no `setBalance()` and no `getPin()`, and what could go wrong if balance were public?**

The `MoMoWallet` class has no `setBalance()` or `getPin()` methods to maintain data integrity and security:

1. **No `setBalance()`**: The balance should only change through controlled operations (deposit, withdraw, transfer) that enforce business rules. If we allowed direct balance modification, users could:
   - Set negative balances
   - Bypass transaction counting
   - Circumvent daily withdrawal limits
   - Create money out of thin air without proper validation

2. **No `getPin()`**: The PIN is sensitive security information that should never be exposed, even to read. It should only be used internally for verification. Exposing it would compromise wallet security.

3. **If balance were public**: 
   - Anyone could directly modify `wallet.balance = 1000000` without any validation
   - Transaction counts would be inaccurate
   - Daily limits could be bypassed
   - The integrity of financial transactions would be compromised
   - Audit trails would be incomplete

Encapsulation ensures that all changes go through validated methods, maintaining data consistency and security.

---

### Question 2: Inheritance

**Class Hierarchy Diagram:**
```
                    Vehicle
                       |
        +-------------+-------------+
        |             |             |
     Trotro        Taxi      IntercityBus
                                   |
                                VipBus
```

**Attempting to override `getRegistrationNumber()` in Taxi:**

If we try to override the `getRegistrationNumber()` method in the `Taxi` class:

```java
@Override
public String getRegistrationNumber() {
    return "TAXI-" + super.getRegistrationNumber();
}
```

**Compiler Error:**
```
Taxi.java:10: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

**Explanation:**

The error occurs because `getRegistrationNumber()` is declared as `final` in the `Vehicle` class:
```java
public final String getRegistrationNumber()
```

The `final` keyword prevents subclasses from overriding the method. This design decision ensures that:
- The registration number retrieval behavior remains consistent across all vehicle types
- No subclass can alter how registration numbers are accessed
- The integrity of vehicle identification is maintained
- The method's behavior is guaranteed and cannot be changed by inheritance

This is a deliberate design choice to protect critical functionality from being modified in subclasses.

---

### Question 3: Polymorphism

**Compile-time vs Run-time Polymorphism:**

**Compile-time Polymorphism (Method Overloading):**
- The two `calculateBonus()` methods in the `Payroll` class demonstrate compile-time polymorphism:
  ```java
  public static double calculateBonus(Employee e)           // 10% default
  public static double calculateBonus(Employee e, double percent)  // custom %
  ```
- The compiler determines which method to call based on the number and type of arguments
- This decision is made at compile-time

**Run-time Polymorphism (Method Overriding):**
- The `calculatePay()` and `getRole()` methods demonstrate run-time polymorphism:
  - `Employee` defines `calculatePay()` and `getRole()`
  - `HourlyEmployee`, `CommissionEmployee`, and `Intern` override these methods
  - Each subclass provides its own implementation
- When we call `employee.calculatePay()` on an `Employee[]` array, the JVM determines which version to execute based on the actual object type at runtime
- The `toString()` method in `Employee` calls `getRole()` and `calculatePay()`, which are resolved at runtime

**Why each employee prints the correct role:**

Even though the array type is `Employee[]`, each element contains a reference to a specific subclass object (`HourlyEmployee`, `CommissionEmployee`, etc.). When we call `toString()` on an array element:

1. The `Employee.toString()` method is invoked
2. Inside `toString()`, it calls `getRole()` and `calculatePay()`
3. Java's dynamic method dispatch (run-time polymorphism) determines which version of these methods to call based on the **actual object type**, not the reference type
4. If the object is an `HourlyEmployee`, it calls `HourlyEmployee.getRole()` which returns "Hourly"
5. If the object is a `CommissionEmployee`, it calls `CommissionEmployee.getRole()` which returns "Commission"

This is the essence of polymorphism: the same method call produces different behavior based on the actual object type at runtime.

---

### Question 4: Abstraction

**Attempting to instantiate `Notification` directly:**

If we try to create a `Notification` object directly in `main()`:
```java
Notification n = new Notification("test@example.com", "Test message");
```

**Compiler Error:**
```
NotificationTest.java:10: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("test@example.com", "Test message");
                         ^
1 error
```

**Explanation:**

The error occurs because `Notification` is declared as an `abstract class`:
```java
public abstract class Notification
```

Abstract classes:
- Cannot be instantiated directly with the `new` keyword
- May contain abstract methods (methods without implementation)
- Must be subclassed, and the subclass must implement all abstract methods
- Serve as templates or contracts for concrete implementations

In our case, `Notification` has three abstract methods:
- `String getChannel()`
- `boolean isValidRecipient()`
- `double getCost()`

These methods have no implementation in `Notification` and must be implemented by concrete subclasses like `SmsNotification`, `EmailNotification`, and `PushNotification`.

**Why `Notification` is an abstract class while `Schedulable` is an interface:**

1. **`Notification` is an abstract class because:**
   - It contains both abstract methods AND concrete implementation (`send()` method)
   - It has state (private fields: `recipient` and `message`)
   - It has a constructor to initialize these fields
   - It provides common functionality (`send()`, `getRecipient()`, `getMessage()`) that all notifications share
   - It represents a "is-a" relationship: SmsNotification IS-A Notification

2. **`Schedulable` is an interface because:**
   - It only defines a contract (the `schedule()` method) without any implementation
   - It has no state (no fields)
   - It represents a capability or behavior: "can be scheduled"
   - Not all notifications are schedulable (PushNotification is NOT schedulable)
   - It represents a "can-do" relationship: SmsNotification CAN-DO scheduling
   - Classes can implement multiple interfaces, allowing flexible composition of behaviors

The design follows the principle: "Use abstract classes for shared implementation and state; use interfaces for shared contracts and capabilities."

---

## AI Tool Usage Statement

**AI tools used:** Yes, I used AI assistance (ChatGPT/Kiro AI) for the following purposes:

1. **Understanding concepts**: Asked for clarification on Java OOP principles like encapsulation, inheritance, polymorphism, and abstraction
2. **Code structure guidance**: Received suggestions on proper class organization and method signatures
3. **Error messages**: Used AI to understand compiler errors and how to fix them
4. **Testing strategies**: Got ideas on comprehensive test cases to cover all requirements
5. **Documentation**: Asked for help in writing clear explanations for the README questions

However, all code was written and tested by me, and I understand every line of the implementation. I can explain the logic, design decisions, and answer questions about any part of the code.

---

## Repository Structure
```
dcit201-assignment1-java-[studentID]/
├── .gitignore
├── README.md
├── q1-encapsulation/
│   ├── MoMoWallet.java
│   └── WalletTest.java
├── q2-inheritance/
│   ├── Vehicle.java
│   ├── Trotro.java
│   ├── Taxi.java
│   ├── IntercityBus.java
│   ├── VipBus.java
│   └── VehicleTest.java
├── q3-polymorphism/
│   ├── Employee.java
│   ├── HourlyEmployee.java
│   ├── CommissionEmployee.java
│   ├── Intern.java
│   ├── Payroll.java
│   └── PayrollTest.java
└── q4-abstraction/
    ├── Notification.java
    ├── Schedulable.java
    ├── SmsNotification.java
    ├── EmailNotification.java
    ├── PushNotification.java
    ├── NotificationService.java
    └── NotificationTest.java
```

---

## Notes

- All programs compile without errors or warnings
- Each question is in its own folder as required
- All class, method, and parameter names match the specification
- Each file includes a comment header with name, student ID, and question number
- The `.gitignore` file excludes `*.class` files from version control
- Each test program demonstrates both successful and failing cases
- All code follows Java naming conventions and best practices
