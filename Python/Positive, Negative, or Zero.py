balance = float(input("Enter account balance: "))

if balance > 0:
    print("Positive Balance")
elif balance < 0:
    print("Negative Balance")
else:
    print("Zero Balance")