
purchase_amount = float(input("Enter purchase amount: "))

if purchase_amount < 0:
    print("Invalid Purchase Amount")
else:
    if purchase_amount >= 500:
        discount_rate = 20
    elif purchase_amount >= 200:
        discount_rate = 10
    elif purchase_amount >= 100:
        discount_rate = 5
    else:
        discount_rate = 0

    discount_amount = purchase_amount * discount_rate / 100
    final_price = purchase_amount - discount_amount

    print(f"Original Price: ${purchase_amount:.2f}")
    print(f"Discount: ${discount_amount:.2f}")
    print(f"Final Price: ${final_price:.2f}")