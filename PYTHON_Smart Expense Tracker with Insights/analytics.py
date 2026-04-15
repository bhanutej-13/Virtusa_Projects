from datetime import datetime
import matplotlib.pyplot as plt

def monthly_summary(expenses):
    month = int(input("Enter month: "))
    year = int(input("Enter year: "))
    total = 0
    count = 0
    for expense in expenses:
        date_obj = datetime.strptime(expense["date"], "%Y-%m-%d")

        if date_obj.month == month and date_obj.year == year:
            total += expense["amount"]
            count += 1
    if count == 0:
        print("No expenses found for given month")
        return
    print("\nMonthly Summary:")
    print("Total Spending :", total)
    print("Average Expense:", round(total / count, 2))
    print("Transactions   :", count)

def category_breakdown(expenses):
    if len(expenses) == 0:
        print("No expenses available")
        return {}
    totals = {}
    for expense in expenses:
        category = expense["category"]
        if category not in totals:
            totals[category] = 0
        totals[category] += expense["amount"]
    print("\nCategory Breakdown")
    for category in totals:
        print(category, ":", totals[category])
    return totals

def highest_spending_category(expenses):
    totals = category_breakdown(expenses)
    if len(totals) == 0:
        return
    max_category = ""
    max_amount = 0
    for category in totals:
        if totals[category] > max_amount:
            max_amount = totals[category]
            max_category = category
    print("\nHighest Spending Category")
    print(max_category, ":", max_amount)

def show_pie_chart(expenses):
    totals = category_breakdown(expenses)
    if len(totals) == 0:
        return
    labels = []
    values = []
    for category in totals:
        labels.append(category)
        values.append(totals[category])
    plt.pie(values, labels=labels, autopct="%1.1f%%")
    plt.title("Expense Category Distribution")
    plt.show()

