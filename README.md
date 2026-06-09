# Banker's Algorithm

This project checks whether a system is in a safe state using Banker's Algorithm.

The program takes:

- total number of resource types
- total amount of each resource
- total number of processes
- max matrix
- allocation matrix

Then it calculates:

- available resources
- need matrix
- safe or unsafe state
- safe sequence, if the system is safe

## Requirements

Install Java JDK and make sure `javac` and `java` work from the terminal.

Check Java installation:

```powershell
java --version
javac --version
```

## Compile

From the project root folder, run:

```powershell
javac -d .\bin .\src\App.java .\src\BankersAlgorithm.java
```

This compiles the source files from `src` and stores the `.class` files in `bin`.

## Run

After compiling, run:

```powershell
java -cp .\bin App
```

## Input Order

The program asks for input in this order:

1. resource count
2. total resources
3. process count
4. max matrix
5. allocation matrix

For a `5 x 3` example:

- 5 processes: `P1` to `P5`
- 3 resources: `R1`, `R2`, `R3`

## Sample Safe Input

Paste these values one by one when the program asks:

```text
3
10
5
7
5
7 5 3
3 2 2
9 0 2
2 2 2
4 3 3
0 1 0
2 0 0
3 0 2
2 1 1
0 0 2
```

Expected result:

```text
The system is in a safe state.
```

One possible safe sequence:

```text
P2 -> P4 -> P5 -> P1 -> P3
```

## Sample Unsafe Input

This example uses the same max and allocation matrices, but total resources are lower.

```text
3
8
4
5
5
7 5 3
3 2 2
9 0 2
2 2 2
4 3 3
0 1 0
2 0 0
3 0 2
2 1 1
0 0 2
```

Expected result:

```text
The system is not in a safe state.
```

## Formula

Need matrix:

```text
Need = Max - Allocation
```

Available resources:

```text
Available = Total Resources - Total Allocation
```

## Files

- `src/App.java`: handles input, output, validation, and program flow
- `src/BankersAlgorithm.java`: contains the Banker's Algorithm logic
