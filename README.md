Petri Lab

Meirkhat Medilkhan

1. What the program does

it is a program about microbes in a dish
Microbes eat and lose energy divide and die
Time goes step by step one step is one tick

2. How to run

You need Java 17 or more newe

```
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

3. Screenshots
![main.png](docs/screenshots/main.png)
![main1.png](docs/screenshots/main1.png)
![tests.png](docs/screenshots/tests.png)
![classes.png](docs/screenshots/classes.png)
4. Questions

why is there no setter for species energy and generation?
Species does not change
Energy changes only when the microbe eats lives
or divides
Generation is set when a new microbe is born

Why does tick save before?
New microbes are added during the tick, so count gets bigger.
before keeps the old number.
So new microbes start only in the next tick.

One bug and how I fixed it
I wroted the fields but no constructor
IntelliJ showed a red error on final String species because it had no value and
i added a constructor and the error was gone

5. AI Use
Claude was helping me to understand and learn topics that i had problems with
And summarise 
