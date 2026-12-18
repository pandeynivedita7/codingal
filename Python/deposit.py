initial_deposit = float(input("Enter initial deposit: "))
interest_rate = float(input("Enter annual interest rate (%): "))
years = int(input("Enter number of years: "))

if initial_deposit < 0 or interest_rate < 0 or years < 1:
    print("Invalid Input")
else:
    balance = initial_deposit

    for year in range(1, years + 1):
        balance = balance * (1 + interest_rate / 100)
        print(f"Year {year}: ${balance:.2f}")