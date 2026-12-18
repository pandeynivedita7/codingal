
customers = int(input("Enter number of customers: "))

for customer in range(1, customers + 1):
    print(f"Reminder sent to Customer {customer}")

print(f"Total reminders: {customers}")


################################
hourly_rate = float(input("Hourly rate: "))

total_hours = 0

for day in range(1, 6):
    hours = float(input(f"Day {day} hours: "))
    total_hours += hours

gross_pay = hourly_rate * total_hours

print(f"Total hours: {total_hours:.2f}")
print(f"Gross pay: ${gross_pay:.2f}")
###############################

feedback = input("Feedback: ")

vowels = 0
spaces = 0

for character in feedback:
    if character.lower() in "aeiou":# if character in"aeiouAEIOU":
        vowels += 1
    elif character == " ":
        spaces += 1

print(f"Vowels: {vowels}")
print(f"Spaces: {spaces}")

################################
prices = [10, 20, 15, 5, 50]
subtotal = 0
for price in prices:
    subtotal += price
tax_rate = float(input("Tax rate: "))
tax = subtotal * tax_rate / 100
total = subtotal + tax
print(f"Subtotal: ${subtotal:.2f}")
print(f"Tax: ${tax:.2f}")
print(f"Total: ${total:.2f}")
################################
balance = 500.00

withdrawal = float(input("Enter withdrawal: "))

while withdrawal <= 0 or withdrawal > balance:
    print("Invalid amount. Try again.")
    withdrawal = float(input("Enter withdrawal: "))

balance -= withdrawal

print("Withdrawal successful.")
print(f"Remaining balance: ${balance:.2f}")