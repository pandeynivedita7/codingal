
# Warehouse Product Search

# Step 1: Create a list of products
products = [
    "Laptop",
    "Mouse",
    "Keyboard",
    "Monitor",
    "Printer",
    "Headphones"
]

# Step 2: Ask the user for a product name
search_product = input("Search product: ")

# Step 3: Initialize a flag
found = False

# Step 4: Search for the product
for product in products:
    print("Checking", product)

    if product.lower() == search_product.lower():
        found = True
        break

# Step 5: Display the result
if found:
    print("Product found!")
else:
    print("Product not found.")
