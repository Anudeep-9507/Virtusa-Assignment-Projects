import csv
import os
from datetime import datetime
from collections import defaultdict

try:
    import matplotlib.pyplot as plt
    CHART_AVAILABLE = True
except ImportError:
    CHART_AVAILABLE = False
    print("Note: matplotlib not installed. Charts will not work.")

CSV_FILE = "expenses.csv"
HEADERS = ["date", "category", "amount", "description"]

CATEGORIES = ["Food", "Transport", "Entertainment", "Health", "Education", "Utilities", "Other"]


def load_expenses():
    expenses = []
    if not os.path.exists(CSV_FILE):
        return expenses

    with open(CSV_FILE, "r") as f:
        reader = csv.DictReader(f)
        for row in reader:
            row["amount"] = float(row["amount"])
            expenses.append(row)

    return expenses


def save_expense(date, category, amount, description):
    file_exists = os.path.exists(CSV_FILE)

    with open(CSV_FILE, "a", newline="") as f:
        writer = csv.DictWriter(f, fieldnames=HEADERS)
        if not file_exists:
            writer.writeheader()
        writer.writerow({
            "date": date,
            "category": category,
            "amount": amount,
            "description": description
        })


def add_expense():
    print("\n--- Add New Expense ---")

    date_input = input("Enter date (YYYY-MM-DD) or press Enter for today: ").strip()
    if not date_input:
        date_input = datetime.today().strftime("%Y-%m-%d")
    else:
        try:
            datetime.strptime(date_input, "%Y-%m-%d")
        except ValueError:
            print("Invalid date format. Use YYYY-MM-DD.")
            return

    print("\nCategories:")
    for i, cat in enumerate(CATEGORIES, 1):
        print(f"  {i}. {cat}")

    cat_choice = input("Choose category number: ").strip()
    if not cat_choice.isdigit() or int(cat_choice) < 1 or int(cat_choice) > len(CATEGORIES):
        print("Invalid category choice.")
        return
    category = CATEGORIES[int(cat_choice) - 1]

    amount_input = input("Enter amount (in Rs): ").strip()
    try:
        amount = float(amount_input)
        if amount <= 0:
            print("Amount must be greater than 0.")
            return
    except ValueError:
        print("Invalid amount.")
        return

    description = input("Enter description: ").strip()
    if not description:
        description = "No description"

    save_expense(date_input, category, amount, description)
    print(f"\nExpense of Rs {amount:.2f} added under '{category}' on {date_input}.")


def view_all_expenses():
    expenses = load_expenses()

    if not expenses:
        print("\nNo expenses found.")
        return

    print("\n--- All Expenses ---")
    print(f"{'Date':<12} {'Category':<15} {'Amount':>10}  {'Description'}")
    print("-" * 60)

    total = 0
    for exp in expenses:
        print(f"{exp['date']:<12} {exp['category']:<15} Rs{exp['amount']:>9.2f}  {exp['description']}")
        total += exp["amount"]

    print("-" * 60)
    print(f"{'TOTAL':<28} Rs{total:>9.2f}")
    print(f"\nTotal records: {len(expenses)}")


def monthly_summary():
    expenses = load_expenses()

    if not expenses:
        print("\nNo data available.")
        return

    monthly_totals = defaultdict(float)
    for exp in expenses:
        month_key = exp["date"][:7]
        monthly_totals[month_key] += exp["amount"]

    print("\n--- Monthly Summary ---")
    print(f"{'Month':<12} {'Total Spent':>12}")
    print("-" * 26)

    for month in sorted(monthly_totals.keys()):
        print(f"{month:<12} Rs{monthly_totals[month]:>10.2f}")

    total_all = sum(monthly_totals.values())
    print("-" * 26)
    print(f"{'Grand Total':<12} Rs{total_all:>10.2f}")


def category_wise_total():
    expenses = load_expenses()

    if not expenses:
        print("\nNo data available.")
        return

    cat_totals = defaultdict(float)
    for exp in expenses:
        cat_totals[exp["category"]] += exp["amount"]

    print("\n--- Category-wise Total ---")
    print(f"{'Category':<15} {'Total Spent':>12}")
    print("-" * 30)

    sorted_cats = sorted(cat_totals.items(), key=lambda x: x[1], reverse=True)
    for cat, total in sorted_cats:
        print(f"{cat:<15} Rs{total:>10.2f}")


def highest_spending_category():
    expenses = load_expenses()

    if not expenses:
        print("\nNo data available.")
        return

    cat_totals = defaultdict(float)
    for exp in expenses:
        cat_totals[exp["category"]] += exp["amount"]

    if not cat_totals:
        return

    top_cat = max(cat_totals, key=cat_totals.get)
    print(f"\nHighest Spending Category: {top_cat}")
    print(f"Total Spent: Rs {cat_totals[top_cat]:.2f}")


def generate_pie_chart():
    if not CHART_AVAILABLE:
        print("\nmatplotlib is not installed. Run: pip install matplotlib")
        return

    expenses = load_expenses()

    if not expenses:
        print("\nNo data to generate chart.")
        return

    cat_totals = defaultdict(float)
    for exp in expenses:
        cat_totals[exp["category"]] += exp["amount"]

    labels = list(cat_totals.keys())
    values = list(cat_totals.values())

    plt.figure(figsize=(7, 7))
    plt.pie(values, labels=labels, autopct="%1.1f%%", startangle=140)
    plt.title("Expense Distribution by Category")
    plt.tight_layout()
    plt.savefig("expense_chart.png")
    plt.show()
    print("\nChart saved as 'expense_chart.png'")


def show_menu():
    print("\n=============================")
    print("   Smart Expense Tracker")
    print("=============================")
    print("1. Add Expense")
    print("2. View All Expenses")
    print("3. Monthly Summary")
    print("4. Category-wise Total")
    print("5. Highest Spending Category")
    print("6. Generate Pie Chart")
    print("7. Exit")
    print("=============================")


def main():
    print("Welcome to Smart Expense Tracker!")

    while True:
        show_menu()
        choice = input("Enter your choice (1-7): ").strip()

        if choice == "1":
            add_expense()
        elif choice == "2":
            view_all_expenses()
        elif choice == "3":
            monthly_summary()
        elif choice == "4":
            category_wise_total()
        elif choice == "5":
            highest_spending_category()
        elif choice == "6":
            generate_pie_chart()
        elif choice == "7":
            print("\nGoodbye!")
            break
        else:
            print("Invalid choice. Enter a number between 1 and 7.")


if __name__ == "__main__":
    main()
