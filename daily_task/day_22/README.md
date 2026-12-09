# Day 22 – SQL Transactions

## Overview
Learned how SQL transactions maintain database consistency and reliability using COMMIT, ROLLBACK, SAVEPOINT, ACID properties, AUTOCOMMIT, isolation levels, and row-level locking.

## Topics Covered

1. **Transactions**
   - START TRANSACTION
   - COMMIT
   - ROLLBACK

2. **ACID Properties**
   - Atomicity
   - Consistency
   - Isolation
   - Durability

3. **SAVEPOINT**
   - Creating transaction checkpoints
   - ROLLBACK TO SAVEPOINT
   - Partial transaction rollback

4. **AUTOCOMMIT**
   - Checking autocommit status
   - Enabling and disabling autocommit
   - Understanding automatic commits

5. **Isolation Levels**
   - READ UNCOMMITTED
   - READ COMMITTED
   - REPEATABLE READ
   - SERIALIZABLE

6. **Concurrency Problems**
   - Dirty Read
   - Non-repeatable Read
   - Phantom Read
   - Lost Update

7. **Row-Level Locking**
   - SELECT ... FOR UPDATE
   - Preventing concurrent update conflicts

## Practical Implementation

### Bank Transfer Lab

Created an `accounts` table with sample bank account records.

Implemented a bank transfer using transactions:
- Deducted money from Arun's account.
- Credited money to Bala's account.
- Used COMMIT to save successful changes.
- Used ROLLBACK to restore changes after a forced failure.

### SAVEPOINT Demonstration
Created a SAVEPOINT and rolled back selected operations without cancelling the entire transaction.

### AUTOCOMMIT Demonstration
Disabled automatic commits, performed an update, and used ROLLBACK to restore the original balance.

### Two-Session Concurrency Lab
Used two separate MySQL sessions to demonstrate:
- Lost Update problem.
- Row locking using SELECT ... FOR UPDATE.
- Prevention of conflicting concurrent updates.

## Technologies Used
- MySQL
- MySQL Workbench / MySQL Command Line
- SQL Transactions
- InnoDB Storage Engine

## Files
- `transactions.sql` – Complete SQL practical implementation.
- `screenshots/` – Practical execution screenshots.

## Learning Outcome
Understood how database transactions maintain data integrity, how rollback handles failures, and how isolation levels and row-level locks protect concurrent database operations.

**Key Takeaway:** Transactions ensure reliable database operations by maintaining consistency and preventing incorrect concurrent updates.