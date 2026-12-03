# Day 16 – Concurrency Essentials

## Overview
Implemented a Price Aggregator application using three different approaches to understand Java concurrency and asynchronous programming.

## Concepts Covered
- Threads and ExecutorService
- Runnable vs Callable
- Future and Future.get()
- CompletableFuture
- supplyAsync()
- thenApply()
- thenCombine()
- allOf()
- exceptionally()
- join()
- Sequential vs Concurrent Execution
- Exception Handling in Asynchronous Tasks

## Project: Price Aggregator

### Objective
Fetch prices from three simulated suppliers and compare the execution time of sequential and concurrent approaches.

### Suppliers

| Supplier | Price | Delay |
|---|---:|---:|
| Supplier A | 500 | 2 seconds |
| Supplier B | 600 | 3 seconds |
| Supplier C | 700 | 1 second |

### Implementation

**1. Sequential Execution**
- Fetches prices one after another.
- Uses Thread.sleep() to simulate supplier response time.
- Measures total execution time.

**2. ExecutorService + Callable + Future**
- Creates a fixed thread pool of three threads.
- Executes supplier tasks concurrently.
- Uses Callable to return prices.
- Uses Future.get() to retrieve results.

**3. CompletableFuture**
- Uses supplyAsync() for asynchronous execution.
- Uses allOf() to wait for all supplier tasks.
- Uses exceptionally() to handle supplier failure.
- Simulates Supplier C failure and returns 0 as a fallback price.

## Execution Time Comparison

| Approach | Expected Execution Time |
|---|---:|
| Sequential | ~6 seconds |
| ExecutorService | ~3 seconds |
| CompletableFuture | ~3 seconds |

*Actual timings may vary depending on system performance.*

## Expected Result
- All three approaches successfully demonstrate price fetching.
- Concurrent execution is faster than sequential execution.
- Supplier failure is handled without crashing the application.
- Execution times are compared.

## File Structure

```text
day-16/
│
├── PriceAggregator.java
└── README.md
```

## Key Learning
Understood how Java concurrency works using ExecutorService, Callable, Future and CompletableFuture. Learned how asynchronous execution improves performance when multiple independent I/O-bound tasks are performed simultaneously, and how to handle failures using exceptionally().