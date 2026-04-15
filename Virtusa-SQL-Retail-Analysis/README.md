# Online Retail Sales Analysis

A relational database project that models an online retail store. Includes schema design, realistic sample data, and analytical SQL queries for business insights.

---

## Database Design

### Entity Relationship Overview

```
Customers --< Orders --< Order_Items >-- Products
```

### Tables

| Table | Description |
|-------|-------------|
| Customers | Stores customer info (name, email, city, join date) |
| Products | Product catalog with category and price |
| Orders | Each order placed by a customer with date and status |
| Order_Items | Line items linking orders to products with quantity and price |

---

## Files

| File | Purpose |
|------|---------|
| schema.sql | Creates all 4 tables with primary and foreign keys |
| data.sql | Inserts 15 records per major table |
| queries.sql | 8 analytical queries for business insights |

---

## How to Run

### MySQL
```bash
mysql -u root -p

CREATE DATABASE retail_db;
USE retail_db;
SOURCE schema.sql;
SOURCE data.sql;
SOURCE queries.sql;
```

### PostgreSQL
```bash
psql -U postgres

CREATE DATABASE retail_db;
\c retail_db
\i schema.sql
\i data.sql
\i queries.sql
```

Note: queries.sql uses DATE_FORMAT() which is MySQL-specific. For PostgreSQL, replace it with TO_CHAR(o.order_date, 'YYYY-MM').

---

## Queries and What They Answer

| # | Query | Business Question |
|---|-------|-------------------|
| 1 | Top-Selling Products | Which products sell the most? |
| 2 | Most Valuable Customers | Who spends the most money? |
| 3 | Monthly Revenue | How is revenue trending month by month? |
| 4 | Category-wise Sales | Which product category earns the most? |
| 5 | Inactive Customers | Who joined but never placed an order? |
| 6 | Avg Order Value | Which customers place high-value orders? |
| 7 | Unordered Products | Which products have zero sales? |
| 8 | Top Product per Category | Best performer in each category? |

---

## Sample Output

### Top-Selling Products
```
product_name              category       qty_sold   revenue
HP Laptop 15              Electronics    2          110000.00
Samsung Galaxy S23        Electronics    2          149998.00
Nike Running Shoes        Footwear       4          31996.00
```

### Monthly Revenue
```
month      total_orders   monthly_revenue
2024-01    3              163893.00
2024-02    3              22092.00
2024-03    3              120592.00
```

### Inactive Customers
```
customer_id   name            email                   city
12            Pooja Verma     pooja.verma@gmail.com   Lucknow
13            Siddharth Das   sid.das@gmail.com       Bhubaneswar
```
