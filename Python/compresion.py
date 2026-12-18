numbers = [1, 2, 3, 4, 5]

doubled = [num * 2 for num in numbers]
#new_list = [expression for item in collection]

print(doubled)

numbers = [1, 2, 3, 4, 5]

squares = {
    num: num ** 2
    for num in numbers
}

print(squares)


numbers = [1, 2, 2, 3, 3, 4, 5, 5]

unique_numbers = {num for num in numbers}

print(unique_numbers)