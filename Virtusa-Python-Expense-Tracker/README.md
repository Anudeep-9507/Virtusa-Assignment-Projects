# Smart Expense Tracker with Insights

A simple CLI-based expense tracking application built with Python. You can add expenses, view summaries, and generate a pie chart of your spending habits.

---

## Features

- Add expense with date, category, amount, and description
- View all expenses in a formatted table
- Monthly spending summary
- Category-wise total breakdown
- Shows the highest spending category
- Generates a pie chart using matplotlib
- Data stored persistently in a CSV file

---

## Project Structure

```
Virtusa-Python-Expense-Tracker/
├── main.py
├── expenses.csv
└── README.md
```

---

## How to Run

Make sure Python is installed:
```bash
python --version
```

Install the required library:
```bash
pip install matplotlib
```

Run the application:
```bash
python main.py
```

---

## Categories Available

- Food
- Transport
- Entertainment
- Health
- Education
- Utilities
- Other

---

## Sample Output

```
Welcome to Smart Expense Tracker!

=============================
   Smart Expense Tracker
=============================
1. Add Expense
2. View All Expenses
3. Monthly Summary
4. Category-wise Total
5. Highest Spending Category
6. Generate Pie Chart
7. Exit
=============================
Enter your choice (1-7): 2

--- All Expenses ---
Date         Category        Amount      Description
------------------------------------------------------------
2024-01-05   Food            Rs  450.00  Grocery shopping at BigBasket
2024-01-08   Transport       Rs  120.00  Uber to office
2024-01-10   Food            Rs  200.00  Lunch with friends
...
------------------------------------------------------------
TOTAL                        Rs 8365.00
Total records: 20
```

### Monthly Summary
```
--- Monthly Summary ---
Month        Total Spent
--------------------------
2024-01      Rs   4310.00
2024-02      Rs   4055.00
--------------------------
Grand Total  Rs   8365.00
```

### Highest Spending
```
Highest Spending Category: Food
Total Spent: Rs 2750.00
```

---

## Notes

- If matplotlib is not installed, all features work except the pie chart
- The pie chart is also saved as expense_chart.png in the same folder
- Date must be entered in YYYY-MM-DD format
