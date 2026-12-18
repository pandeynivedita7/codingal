a = 10
b = 3

print(a + b)    # Addition
print(a - b)    # Subtraction
print(a * b)    # Multiplication
print(a / b)    # Division
print(a // b)   # Floor division whole number
print(a % b)    # Remainder 
print(a ** b)   # Power


a = 10
b = 20

print(a == b)
print(a != b)
print(a > b)
print(a < b)
print(a >= b)
print(a <= b)


name1 = "Python"
name2 = "Python"

print(name1 == name2)# TRue


# logical operators and, or, not

age = 20

print(age >= 18 and age <= 60)


username = "admin"
password = "1234"

if username == "admin" and password == "1234":
    print("Login successful")


day = "Saturday"

if day == "Saturday" or day == "Sunday":
    print("Weekend")



is_raining = False

print(not is_raining)# True

x = 10

print(x)


x = 10

x += 5

print(x)

name = "Rahul"
age = 15

print("My name is " + name+" and I am " + str(age) + " years old")


name = "Rahul"
age = 15

print(f"My name is {name}")
print("My name", age)
print(f"I am {age} years old")

price = 125.6789

print(f"Price = {price:.2f}")