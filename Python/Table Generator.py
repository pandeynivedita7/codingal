
# Multiplication Table Generator

# Step 1: Get and validate the table size
size = int(input("Enter table size (1-12): "))

while size < 1 or size > 12:
    print("Please enter a number between 1 and 12.")
    size = int(input("Enter table size (1-12): "))

# Step 2: Generate the multiplication table
print(f"\nMultiplication Table (Size: {size})")

for row in range(1, size + 1):
    for col in range(1, size + 1):
        product = row * col
        print(f"{product:4}", end="")
    print()  # Move to the next row
