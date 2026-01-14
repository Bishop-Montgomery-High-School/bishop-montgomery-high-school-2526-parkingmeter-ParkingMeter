# ParkingMeter Mini Project (Classes + Constructor + Method)

## Goal
This project checks your ability to complete a Java class by writing:
- a constructor
- a method that updates an object’s state

You will edit **only**: `src/main/java/ParkingMeter.java`

Do **not** edit test files or Gradle files.

---

## The Scenario
A city uses parking meters to track remaining parking time.

Each `ParkingMeter` stores:
- how many minutes are currently available
- the cost per minute (a fixed value)
- the next receipt number for purchases

When someone buys more time, the meter either:
- accepts the purchase and returns a receipt, or
- rejects the purchase and returns an error message

---

## Required Behavior

### Instance Variables (already declared)
- `minutesRemaining` (int)
- `costPerMinute` (double, **final**)
- `nextReceiptNumber` (int)

### Constructor
```java
public ParkingMeter(int startingMinutes, double costPerMinute)
```
### When a `ParkingMeter` is created:
- `minutesRemaining` starts at `startingMinutes`
- `costPerMinute` is set from the parameter
- `nextReceiptNumber` starts at `1001`

### Method
```java
public String addTime(int minutesPurchased)
```

### Rules
- If `minutesPurchased` is less than or equal to `0`, return `"Invalid Purchase"` and do not change any instance variables
- Otherwise:
- - compute `cost = costerPerMinute * minutesPurchased`
- - increase `minutesRemaining` by `minutesPurchased`
- - return this exact format `"Receipt 1001, cost $5.0"`
- - increase `nextReceiptNumber` after a successful purchase

### Examples
```java
ParkingMeter meter = new ParkingMeter(30, 0.50);

System.out.println(meter.addTime(10));
// Receipt 1001, cost $5.0

System.out.println(meter.addTime(5));
// Receipt 1002, cost $2.5

System.out.println(meter.addTime(0));
// Invalid purchase
```