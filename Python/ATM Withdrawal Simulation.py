balance = 1000.00

while True:
    print()
    print("1. Withdraw Money")
    print("2. Exit")

    choice = input("Enter choice: ")

    if choice == "1":
        withdrawal = float(input("Enter withdrawal amount: "))

        if withdrawal <= 0:
            print("Invalid Withdrawal Amount")
        elif withdrawal > balance:
            print("Insufficient Funds")
        else:
            balance -= withdrawal
            print("Withdrawal Successful")
            print(f"Remaining Balance: ${balance:.2f}")

    elif choice == "2":
        print("Thank you for using the ATM.")
        break

    else:
        print("Invalid Selection")