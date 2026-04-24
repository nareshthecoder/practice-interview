# Practice Interview - Max Subarray Sum of Length K

## Overview
This project contains Java interview-style problems. One implemented example is finding the maximum sum among all contiguous subarrays of a fixed length `k`.

## Problem Statement
Given an integer array and an integer `k`, find the maximum sum of any contiguous subarray of size `k`.

Example:
- Input: `arr = [2, 1, 5, 1, 3, 2]`, `k = 3`
- Output: `9`

## Approach (Sliding Window)
Instead of summing each window from scratch, the algorithm:
1. Computes the sum of the first window of size `k`.
2. Slides the window one step at a time.
3. Adds the incoming element and removes the outgoing element.
4. Tracks the largest window sum seen so far.

This makes the solution efficient and easy to reason about.

## Complexity
- Time: `O(n)`
- Space: `O(1)`

## Implementation
File: `src/main/java/com/wisssin/MaxSubarraySumOfLengthK.java`

Main method to reuse:
- `findMaxSubarraySum(int[] arr, int k)`

## Input Validation
The method throws `IllegalArgumentException` when:
- `arr` is `null` or empty
- `k <= 0`
- `k > arr.length`

## Run
```powershell
Set-Location "C:\Users\LENOVO\Downloads\stock-ai-analyst\practice-interview"
mvn -q -DskipTests compile
java -cp target/classes com.wisssin.MaxSubarraySumOfLengthK
```

Expected output:
- `Maximum sum of subarray of length 3 is: 9`

