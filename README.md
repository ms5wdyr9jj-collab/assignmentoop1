# Petri Lab: Grow Your First Colony

## What it does

This Java program simulates microbes living in a Petri dish. Each microbe can eat, use energy, divide, and die. The dish stores microbes in a fixed-size array and advances the simulation one tick at a time. `Main` demonstrates the simulation, and `PetriTests` checks the main rules.

## Compile and run

Requires Java 17 or newer. From the project root:

```sh
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

## Screenshots

- Main output: [docs/screenshots/Main-output.png](docs/screenshots/Main-output.png)
- Test output: [docs/screenshots/PetriTests-output.png](docs/screenshots/PetriTests-output.png)

The test run shown reports 13 passed and 0 failed.

## Design notes

There is no setter for `species` because the species is fixed when a microbe is created. There is no setter for `energy` because energy should change only through eating, metabolism, and division. There is no setter for `generation` because it changes only when a daughter is created.

`tick()` saves the original count before processing. This ensures daughters added during this tick do not live or divide until the next tick, and it follows the required simulation order.

A potential bug with adding a very large food value is integer overflow. `eat()` avoids it by comparing the portion with `100 - energy` before adding, then caps energy at 100.

## AI use

OpenAI Codex helped draft and explain the Java implementation and prepare the project documentation and diagram. The student should review the code and be ready to explain and modify it during the defense.

The PNGs are rendered from the program's captured console output; they are not screenshots of the IntelliJ window.
