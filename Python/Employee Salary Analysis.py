
def analyze_salaries(salaries):
    """Return increased salaries and salaries greater than $4,500."""
    
    # Apply a 10% increase using a list comprehension
    increased_salaries = [salary * 1.10 for salary in salaries]
    #new_list = [expression for item in iterable if condition]
    # Select salaries greater than $4,500 using another list comprehension
    high_salaries = [
        salary for salary in increased_salaries
        if salary > 4500
    ]

    return increased_salaries, high_salaries


# Original salary list
salaries = [3500, 4200, 2800, 5100, 3900, 6000]

# Call the function
increased_salaries, high_salaries = analyze_salaries(salaries)

# Display results
print("Original Salaries:")
print(salaries)

print("\nSalaries After 10% Increase:")
print(increased_salaries)

print("\nIncreased Salaries Above $4500:")
print(high_salaries)
# list compresion is a concise way to create lists in Python. 
# It allows you to apply an operation to each item in an iterable (like a list) and optionally filter items based on a condition, all in a single line of code. 
# In this example, we used list comprehensions to calculate increased salaries and filter out those above $4,500.
#new_list = [expression for item in iterable if condition]

