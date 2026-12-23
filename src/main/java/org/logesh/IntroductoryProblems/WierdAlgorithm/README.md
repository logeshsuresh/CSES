# Weird Algorithm

## Problem Statement

Consider an algorithm that takes a positive integer `n` as input.

- If `n` is even, divide it by two.
- If `n` is odd, multiply it by three and add one.

Repeat this process until `n` becomes `1`.

Your task is to simulate the algorithm and print all values of `n` during its execution, including the initial value and the final value `1`.

## Input

The only input line contains an integer `n`.

## Output

Print a line containing all values of `n` during the algorithm, separated by spaces.

## Constraints

- `1 ≤ n ≤ 10⁶`

## Example

**Input**
```text
3
```

**Output**
```text
3 10 5 16 8 4 2 1
```