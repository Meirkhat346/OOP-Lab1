# Petri Lab: Grow Your First Colony

Author: Meirkhat Medilkhan

## 1. What the program does

This program is a small model of a Petri dish with microbes.
A microbe can eat, spend energy, divide and die.
The dish keeps microbes in an array and moves time forward one tick at a time.
Wrong values are replaced or rejected, so the program does not crash.

## 2. How to compile and run

You need Java 17 or newer. Run these commands in the project folder:

```
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

## 3. Screenshots

### Main output

The beginning (invalid input, divisions and a death):

![Main output, start](docs/screenshots/main1.png)

The middle:

![Main output, middle](docs/screenshots/main2.png)

The end:

![Main output, end](docs/screenshots/main3.png)

### Tests

![All tests pass](docs/screenshots/tests.png)

### Class diagram

![Class diagram](docs/classes.png)

## 4. In my own words

**Why is there no setter for species, energy and generation?**

The species of a microbe never changes, so it is `final`.
Energy must change only by the rules: the microbe eats, lives or divides.
If there was `setEnergy()`, anyone could write any number, for example 500.
Generation changes only when a daughter is born, so nobody should edit it by hand.

**Why does `tick()` save `before`?**

During `tick()` new daughters are added to the array and `count` grows.
`before` is the number of microbes that were there before the division.
The loop goes only over the old microbes, so daughters start to live from the next tick.
Today a daughter cannot divide at once, but if the rules change (for example, divide at 40 energy),
a loop up to `count` would also divide the new daughters in the same tick.

**One bug I met and how I fixed it**

At the start I wrote only the fields of `Microbe`, and IntelliJ showed a red error on
`private final String species`. A `final` field must get a value, but I had no constructor.
I fixed it by writing a constructor that sets `species` in both parts of `if-else`.

## 5. AI Assistance

I used an AI assistant (Claude). It wrote the code, the tests, the class diagram and the draft of this README,
took the screenshots, and explained Java and OOP ideas to me.
I studied the code to understand it and to prepare for the defense.
