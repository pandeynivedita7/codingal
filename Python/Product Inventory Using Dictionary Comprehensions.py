products = {
    "Laptop": 1200,
    "Mouse": 40,
    "Keyboard": 80,
    "Monitor": 300,
    "Headphones": 150
}


def update_prices(products, discount_rate):
    """Apply a discount to all product prices and return a new dictionary."""
    
    discounted_products = {
        product: round(price * (1 - discount_rate), 2)
        for product, price in products.items()
    }
    # The dictionary comprehension iterates over each product and its price in the original products dictionary. 
    # It applies the discount by multiplying the price by (1 - discount_rate) and rounds the result to two decimal places. 
    # The new discounted prices are stored in a new dictionary called discounted_products, which is then returned.
    # dict_name = {key: value for key, value in iterable if condition}
    
    return discounted_products


# Apply 15% discount
discounted_products = update_prices(products, 0.15)

# Select products with discounted prices greater than $100
expensive_products = {
    product: price
    for product, price in discounted_products.items()
    if price > 100
}

print("Original Inventory:")
print(products)

print("\nDiscounted Inventory:")
print(discounted_products)

print("\nProducts Above $100:")
print(expensive_products)