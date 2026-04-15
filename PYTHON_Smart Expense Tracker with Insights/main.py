from storage import load_expenses
from expense_manager import create_expense, display_expenses, remove_expense
from analytics import (
    monthly_summary,
    category_breakdown,
    highest_spending_category,
    show_pie_chart
)


def show_menu():
    print("\n" + "=" * 35)
    print("     SMART EXPENSE TRACKER")
    print("=" * 35)
    print("1. Add Expense")
    print("2. View Expenses")
    print("3. Delete Expense")
    print("4. Monthly Summary")
    print("5. Category Breakdown")
    print("6. Highest Spending Category")
    print("7. Show Pie Chart")
    print("8. Exit")
    print("=" * 35)


def main():
    expenses = load_expenses()

    while True:
        show_menu()
        choice = input("Enter your choice: ")

        if choice == "1":
            create_expense(expenses)

        elif choice == "2":
            display_expenses(expenses)

        elif choice == "3":
            remove_expense(expenses)

        elif choice == "4":
            monthly_summary(expenses)

        elif choice == "5":
            category_breakdown(expenses)

        elif choice == "6":
            highest_spending_category(expenses)

        elif choice == "7":
            show_pie_chart(expenses)

        elif choice == "8":
            print("Thank you for using Smart Expense Tracker")
            break

        else:
            print("Invalid choice. Please try again.")


if __name__ == "__main__":
    main()