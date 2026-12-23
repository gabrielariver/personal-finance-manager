
-- =====================================================
-- PersonalFinanceManager
-- Database Schema
-- PostgreSQL 18
-- Day 15: Database Modeling
-- =====================================================

-- Database: personal_finance_db
-- This script must be executed while connected
-- to the personal_finance_db database.

-- =====================================================
-- 1. TRANSACTIONS TABLE
-- =====================================================

CREATE TABLE IF NOT EXISTS transacciones (
    -- Unique identifier generated automatically
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,

    -- Transaction category
    categoria VARCHAR(100) NOT NULL,

    -- Transaction amount (up to 10 integer digits
    -- and 2 decimal places)
    monto NUMERIC(12,2) NOT NULL,

    -- Prevent negative transaction amounts
    CONSTRAINT chk_monto_no_negativo
        CHECK (monto >= 0)
);

-- =====================================================
-- 2. VERIFY TABLE STRUCTURE AND CONTENT
-- =====================================================

-- Display the records stored in the table
SELECT id, categoria, monto
FROM transacciones
ORDER BY id;

-- =====================================================
-- END OF SCHEMA
-- =====================================================
