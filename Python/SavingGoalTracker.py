
# Savings Goal Tracker

# Step 1: Ask the user for a savings goal
goal = float(input("Enter your savings goal: "))

while goal <= 0:
    print("Savings goal must be greater than zero.")
    goal = float(input("Enter your savings goal: "))

# Step 2: Ask for the monthly deposit
deposit = float(input("Enter your monthly deposit: "))

while deposit <= 0:
    print("Monthly deposit must be greater than zero.")
    deposit = float(input("Enter your monthly deposit: "))

# Step 3: Initialize variables
savings = 0
months = 0

# Step 4: Add deposits until the goal is reached
while savings < goal:
    savings = savings + deposit
    months = months + 1

# Step 5: Display the results
print("\n--- Savings Summary ---")
print(f"Savings goal: {goal:.0f}")
print(f"Monthly deposit: {deposit:.0f}")
print(f"Months required: {months}")
print(f"Final savings: ${savings:.2f}")
