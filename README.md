# Java

Exercises, algorithms, and practice programs written while learning Java (covering CSE 101 coursework and personal practice).

## 📁 Project Structure

```text
Java/
├── .gitignore
├── README.md
└── 2d-arrays/
    ├── ClassNotes.java
    ├── CalculateDistance.java
    └── bacteria-colony/
        ├── BacteriaColony.java
        ├── colony.txt
        ├── colony2.txt
        ├── result.txt
        └── result2.txt
```

## 📌 Topics & Programs

### 📂 `2d-arrays/`
* **`ClassNotes.java`** — Builds a dynamic 2D grade matrix from user input (students and exams), then finds the highest-averaging student (row-wise average) and the hardest exam (column-wise average).
* **`CalculateDistance.java`** — Computes Euclidean distances between stations stored in a 2D coordinate matrix to find the closest and farthest pairs.
* **`bacteria-colony/BacteriaColony.java`** — Simulates a 2D bacteria colony (Conway's Game of Life rules) across `N` generations by reading an initial grid from a `.txt` file (`colony.txt`, `colony2.txt`) and writing the resulting grid and alive count to an output file (`result.txt`, `result2.txt`).

## 🚀 How to Run

Navigate into the relevant folder, compile, and run:

```bash
cd 2d-arrays
javac ClassNotes.java
java ClassNotes
```

```bash
cd 2d-arrays/bacteria-colony
javac BacteriaColony.java
java BacteriaColony
```
