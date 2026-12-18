
number = int(input("Enter a number (1-10): "))

while number < 1 or number > 10:
    print("Invalid number. Please enter a number between 1 and 10.")
    number = int(input("Enter a number (1-10): "))

for row in range(1, number + 1):
    for column in range(1, 11):
        result = row * column
        print(f"{row} x {column} = {result}")

    print()