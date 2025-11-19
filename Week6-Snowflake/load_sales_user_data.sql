-- ==========================================================
-- SCRIPT NAME  : load_sales_user_src_files.sql
-- DESCRIPTION  : Demonstrates loading src_files from all 3 types of  stages -- user/table/internal stages
-- FILE USED    : sales_user.csv
-- ==========================================================

-- STEP 1: Switch to your working src_filesbase and schema
USE DataBASE DEMO_DB;
USE SCHEMA PUBLIC;

-- ==========================================================
-- 1️⃣  LOAD src_files USING USER STAGE (@~)
-- ==========================================================

-- Create table
CREATE OR REPLACE TABLE sales_user_stage (
  id INT,
  product STRING,
  category STRING,
  quantity INT,
  price FLOAT,
  sale_date DATE,
  region STRING
);

-- Upload file to user stage
PUT file://C:\src_files\sales_user.csv @~ AUTO_COMPRESS=TRUE;

-- Load src_files into table
COPY INTO sales_user_stage
FROM @~
FILE_FORMAT = (TYPE='CSV' SKIP_HEADER=1 FIELD_OPTIONALLY_ENCLOSED_BY='"');

-- Verify load
SELECT * FROM sales_user_stage;

-- ==========================================================
-- 2️⃣  LOAD src_files USING TABLE STAGE (@%table_name)
-- ==========================================================

-- Create table
CREATE OR REPLACE TABLE sales_table_stage (
  id INT,
  product STRING,
  category STRING,
  quantity INT,
  price FLOAT,
  sale_date DATE,
  region STRING
);

-- Upload file to the table stage
PUT file://C:\src_files\sales_user.csv @%sales_table_stage AUTO_COMPRESS=TRUE;

-- Load src_files into the table
COPY INTO sales_table_stage
FROM @%sales_table_stage
FILE_FORMAT = (TYPE='CSV' SKIP_HEADER=1 FIELD_OPTIONALLY_ENCLOSED_BY='"');

-- Verify load
SELECT * FROM sales_table_stage;

-- ==========================================================
-- 3️⃣  LOAD src_files USING NAMED INTERNAL STAGE (@my_internal_stage)
-- ==========================================================

-- Create a named stage
CREATE OR REPLACE STAGE my_internal_stage;

-- Upload file to named stage
PUT file://C:\src_files\sales_user.csv @my_internal_stage AUTO_COMPRESS=TRUE;

-- Create table
CREATE OR REPLACE TABLE sales_named_stage (
  id INT,
  product STRING,
  category STRING,
  quantity INT,
  price FLOAT,
  sale_date DATE,
  region STRING
);

-- Load src_files from named stage
COPY INTO sales_named_stage
FROM @my_internal_stage
FILE_FORMAT = (TYPE='CSV' SKIP_HEADER=1 FIELD_OPTIONALLY_ENCLOSED_BY='"');

-- Verify load
SELECT * FROM sales_named_stage;

-- ==========================================================
-- 🎯 DONE
-- ==========================================================
