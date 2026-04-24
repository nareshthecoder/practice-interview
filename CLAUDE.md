# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

A collection of standalone Java interview-style algorithm problems. Each problem is a self-contained class with its own `main` method in `src/main/java/com/wisssin/`. There are no tests, no frameworks, and no dependencies beyond the JDK.

## Build & Run

Java 17, Maven project. No test suite exists.

```bash
# Compile
mvn -q compile

# Run a specific problem (each class has its own main)
java -cp target/classes com.wisssin.MaxSubarraySumOfLengthK
java -cp target/classes com.wisssin.RemoveDuplicatesFromSortedArray
java -cp target/classes com.wisssin.Solution

# Run via Main (delegates to a single problem class)
java -cp target/classes com.wisssin.Main
```

## Architecture

- **No shared state or dependencies between classes.** Each `.java` file is an independent problem solution with its own `main`.
- `Main.java` is a thin entry point that delegates to one problem's `main` — update it to point at whichever problem you want to run by default.
- `Solution.java` contains a reusable sliding-window max-subarray-sum implementation.
- Subpackage `com.wisssin.string` exists for string-specific problems.

## Patterns

- Problems use arrays and basic data structures (no external libs).
- Input validation typically throws `IllegalArgumentException`.
- Common techniques: sliding window, two pointers, hashing.
