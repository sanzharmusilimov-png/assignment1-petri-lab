# Petri Lab — Grow Your First Colony

## 1. Overview

This Java program simulates a colony of microbes in a Petri dish.
Each microbe spends energy every tick and can divide when it has enough energy.
The simulation runs for eight ticks and reports births, deaths and the strongest surviving microbe.

## 2. Compile and run

Use Java 17 or newer. Run these commands from the project directory:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

## 3. Results and class diagram

After eight ticks, five microbes were alive. Luna had the most energy (41),
and the average energy was 34.8. All 12 tests passed.

![Simulation output after eight ticks](docs/screenshots/main.png)

![Test output showing 12 passed and 0 failed](docs/screenshots/tests.png)

![UML class diagram of PetriDish and Microbe](docs/classes.png)

## 4. Design decisions and debugging

- Why do species, energy and generation have no public setters?
  [A microbe keeps the same species for its whole life. Its energy changes when it eats, lives or divides. A daughter gets her generation from her parent. Public setters would let other code bypass these rules.]
- Why does tick() save the starting count in before?
  [before stores the number of microbes at the start of the tick. If a daughter is born during that tick, count increases, but before stays the same. This makes the loop skip the daughter until the next tick, even if the division rules change later.]
- What problem did I encounter, and how did I fix it?
  [I tried to copy a screenshot from Downloads, but the file was missing at that path. I used gnome-screenshot to save both images directly in docs/screenshots. Then I ran ls -lh and checked that main.png and tests.png both had a nonzero size.]

## 5. AI use

I set up the project on Ubuntu, compiled the Java classes, ran the eight-tick simulation, and confirmed that all 12 tests passed. I also saved the output screenshots and committed the project files to Git. ChatGPT provided  helped draft the README, and guided me through creating the UML diagram.


