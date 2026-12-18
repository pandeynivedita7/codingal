
def calculate_final_price(price, discount=0.10):
    """Calculate and return the discount amount and final price."""
    discount_amount = price * discount
    final_price = price - discount_amount

    return discount_amount, final_price


# Get and validate the product price
while True:
    try:
        price = float(input("Enter product price: "))

        if price >= 0:
            break
        else:
            print("Price cannot be negative.")

    except ValueError:
        print("Invalid input. Please enter a valid price.")


# Ask the user which discount to use
while True:
    choice = input("Use standard discount? yes/no: ").strip().lower()

    if choice == "yes":
        # Demonstrate the default argument
        discount_amount, final_price = calculate_final_price(price)
        discount_rate = 0.10
        break

    elif choice == "no":
        # Ask for a custom discount
        while True:
            try:
                discount_percent = float(input("Enter custom discount percentage: "))

                if 0 <= discount_percent <= 100:
                    discount_rate = discount_percent / 100
                    break
                else:
                    print("Discount must be between 0% and 100%.")

            except ValueError:
                print("Invalid input. Please enter a valid percentage.")

        # Demonstrate a custom argument
        discount_amount, final_price = calculate_final_price(price, discount_rate)
        break

    else:
        print("Please enter yes or no.")


# Display results
print(f"Original Price: ${price:.2f}")
print(f"Discount Rate: {discount_rate * 100:.0f}%")
print(f"Discount Amount: ${discount_amount:.2f}")
print(f"Final Price: ${final_price:.2f}")
