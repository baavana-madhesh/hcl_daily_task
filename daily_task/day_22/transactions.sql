
-- HCL DAILY TASK
-- DAY 22: SQL TRANSACTIONS
-- Topics: COMMIT, ROLLBACK, SAVEPOINT, ACID,
-- AUTOCOMMIT, ISOLATION LEVELS, LOST UPDATE,
-- SELECT FOR UPDATE

CREATE DATABASE IF NOT EXISTS day_22;
USE day_22;

-- 1. TABLE CREATION

CREATE TABLE IF NOT EXISTS accounts (
    account_id INT PRIMARY KEY,
    account_holder VARCHAR(50) NOT NULL,
    balance DECIMAL(10,2) NOT NULL,
    CHECK (balance >= 0)
) ENGINE = InnoDB;

INSERT IGNORE INTO accounts VALUES
(101, 'Arun', 10000.00),
(102, 'Bala', 5000.00);

SELECT * FROM accounts;

-- 2. SUCCESSFUL TRANSACTION USING COMMIT

START TRANSACTION;

UPDATE accounts
SET balance = balance - 2000
WHERE account_id = 101;

UPDATE accounts
SET balance = balance + 2000
WHERE account_id = 102;

SELECT * FROM accounts;

COMMIT;

SELECT * FROM accounts;

-- 3. ROLLBACK DEMONSTRATION

START TRANSACTION;

UPDATE accounts
SET balance = balance - 1000
WHERE account_id = 101;

SELECT * FROM accounts;

ROLLBACK;

SELECT * FROM accounts;

-- 4. SAVEPOINT DEMONSTRATION

START TRANSACTION;

UPDATE accounts
SET balance = balance - 500
WHERE account_id = 101;

SAVEPOINT after_debit;

UPDATE accounts
SET balance = balance + 1000
WHERE account_id = 102;

ROLLBACK TO SAVEPOINT after_debit;

SELECT * FROM accounts;

COMMIT;

SELECT * FROM accounts;

-- 5. AUTOCOMMIT DEMONSTRATION

SELECT @@autocommit;

SET autocommit = 0;

START TRANSACTION;

UPDATE accounts
SET balance = balance + 500
WHERE account_id = 101;

SELECT * FROM accounts;

ROLLBACK;

SELECT * FROM accounts;

SET autocommit = 1;

SELECT @@autocommit;

-- 6. ISOLATION LEVELS

SELECT @@transaction_isolation;

SET SESSION TRANSACTION ISOLATION LEVEL READ COMMITTED;
SELECT @@transaction_isolation;

SET SESSION TRANSACTION ISOLATION LEVEL REPEATABLE READ;
SELECT @@transaction_isolation;

SET SESSION TRANSACTION ISOLATION LEVEL SERIALIZABLE;
SELECT @@transaction_isolation;

-- Restore default isolation level
SET SESSION TRANSACTION ISOLATION LEVEL REPEATABLE READ;

-- 7. LOST UPDATE DEMONSTRATION
-- Execute the following setup once after previous sections.

UPDATE accounts
SET balance = 7500
WHERE account_id = 101;

-- SESSION A:
-- START TRANSACTION;
-- UPDATE accounts
-- SET balance = 7500 + 1000
-- WHERE account_id = 101;
-- COMMIT;

-- SESSION B:
-- Execute while Session A has not committed.
-- START TRANSACTION;
-- UPDATE accounts
-- SET balance = 7500 - 500
-- WHERE account_id = 101;
-- COMMIT;

-- Expected result: 7000.00
-- One update is lost because Session B uses
-- a stale, hardcoded balance.

SELECT * FROM accounts
WHERE account_id = 101;

-- 8. PREVENT LOST UPDATE USING SELECT FOR UPDATE
-- Execute setup once after the previous demonstration.

UPDATE accounts
SET balance = 7500
WHERE account_id = 101;

-- SESSION A:
-- START TRANSACTION;
-- SELECT * FROM accounts
-- WHERE account_id = 101
-- FOR UPDATE;
--
-- UPDATE accounts
-- SET balance = balance + 1000
-- WHERE account_id = 101;
--
-- Do not commit yet.

-- SESSION B:
-- START TRANSACTION;
-- SELECT * FROM accounts
-- WHERE account_id = 101
-- FOR UPDATE;
--
-- This query waits until Session A commits.

-- SESSION A:
-- COMMIT;

-- SESSION B:
-- UPDATE accounts
-- SET balance = balance - 500
-- WHERE account_id = 101;
--
-- COMMIT;

-- Expected final balance: 8000.00

SELECT * FROM accounts
WHERE account_id = 101;

-- 9. FINAL VERIFICATION

SELECT * FROM accounts;

SELECT @@autocommit;

SELECT @@transaction_isolation;
