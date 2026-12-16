# Petri Lab: Grow Your First Colony

Author: Meirkhat Medilkhan

## 1. What the program does

This program simulates microbes in a Petri dish.
A microbe eats, spends energy, divides and dies.
The dish moves time forward one tick at a time.

## 2. How to compile and run

```
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

## 3. Screenshots

![Main output](docs/screenshots/main1.png)

![Main output, end](docs/screenshots/main2.png)

![Tests](docs/screenshots/tests.png)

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
