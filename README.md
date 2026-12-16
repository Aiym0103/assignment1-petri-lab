# Petri Lab
## 1. What the program does
Petri Lab is a console-based bacterial colony simulation written in Java. Each `Microbe` object has its own species, energy level, size, and generation, allowing it to consume food, spend energy on metabolism, divide into daughter cells, or die when energy drops to zero. The `PetriDish` class manages a fixed-capacity array of microbes and advances the simulation step by step using ticks. All fields are encapsulated and validated so that invalid values never break the state of the colony.

## 2. How to compile and run
```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests

3. Screenshots
4. Questions
Why no setters for species, energy and generation?
These fields define who the microbe is and how it lives, so outside code should not change them directly. A microbe cannot change its species, and its generation should only grow when it divides. Energy should only change through methods like eat(), live(), and divide() so it always stays between 0 and 100 and the microbe dies properly at 0.

Why does tick() save before?
Saving int before = count; remembers how many microbes were in the dish when the tick started. When microbes divide, their new daughter cells are placed at the end of the array (at index before and after). Even though a new daughter has at most 50 energy and cannot divide yet, saving before makes sure newborn microbes wait until the next tick to act.

A bug I met and how I fixed it:
At first, in eat(int food), I wrote if (energy + food > 100) to cap energy at 100. When a test passed Integer.MAX_VALUE, energy + food overflowed into a negative number and the energy did not change. I fixed it by checking if (food > 100 - energy) instead, which safely caps energy at 100 without overflow.

5. AI use
Used Gemini to clarify edge cases in the rules (like int overflow in eat() and shifting elements in removeDead()) and to draft the README.md structure. All Java classes (Microbe, PetriDish, Main, PetriTests) were written and tested by hand without IDE AI autocomplete.