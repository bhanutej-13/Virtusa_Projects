from datetime import datetime
from storage import save_expenses


def create_expense(expenses):
    try:
        date = input("Date (YYYY-MM-DD): ")
        datetime.strptime(date, "%Y-%m-%d")

        category = input("Category: ").strip()
        amount = float(input("Amount: "))
        description = input("Description: ").strip()

        if amount <= 0:
            print("Input amount <= 0. It must be greater than zero.")
            return

        record = {
            "date": date,
            "category": category,
            "amount": amount,
            "description": description
        }

        expenses.append(record)
        save_expenses(expenses)

        print("Expense added successfully.")

    except ValueError:
        print("Invalid input format.")


def display_expenses(expenses):
    if len(expenses) == 0:
        print("No expenses available.")
        return

    print("\nExpenses:\n")

    for i in range(len(expenses)):
        row = expenses[i]
        print(f"{i+1}. {row['date']} | {row['category']} | ₹{row['amount']:.2f} | {row['description']}")



def remove_expense(expenses):
    display_expenses(expenses)

    if not expenses:
        return

    try:
        idx = int(input("Choose expense number to remove: ")) - 1

        if 0 <= idx < len(expenses):
            removed = expenses.pop(idx)
            save_expenses(expenses)
            print("Removed:", removed)
        else:
            print("Expense number out of range.")

    except ValueError:
        print("Enter a valid number.")