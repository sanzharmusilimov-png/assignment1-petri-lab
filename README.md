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
  [Write your explanation here.]
- Why does tick() save the starting count in before?
  [Explain which microbes belong to the current tick.]
- What problem did I encounter, and how did I fix it?
  [Describe one real problem and how you checked the fix.]

## 5. AI use

I used ChatGPT for step-by-step help with Ubuntu, Git and PlantUML.
It also supplied Java code for Microbe, PetriDish, Main and PetriTests,
and helped draft this README. I compiled the project on Ubuntu, ran the
eight-tick simulation and checked that all 12 tests passed.
