# Petri Lab

Meirkhat Medilkhan

## 1. What the program does

It is a program about microbes in a dish.
Microbes eat, lose energy, divide and die.
Time goes step by step. One step is one tick.

## 2. How to run

You need Java 17 or newer.

```
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

## 3. Screenshots

![Main](docs/screenshots/main1.png)

![Main, end](docs/screenshots/main2.png)

![Tests](docs/screenshots/tests.png)

![Class diagram](docs/classes.png)

## 4. Questions

**Why is there no setter for species, energy and generation?**

Species does not change.
Energy changes only when the microbe eats, lives or divides.
Generation is set when a new microbe is born.
With setters anyone could put a wrong number there.

**Why does `tick()` save `before`?**

New microbes are added during the tick, so `count` gets bigger.
`before` keeps the old number.
So new microbes start only in the next tick.

**One bug and how I fixed it**

I wrote the fields but no constructor.
IntelliJ showed a red error on `final String species`, because it had no value.
I added a constructor and the error was gone.

5. AI Use
Cloude was helping me to understand and learn topics that i had problems with
And summorise all ideas. Anyway, the code was fully written by my self
