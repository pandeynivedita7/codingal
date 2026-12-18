
even_count = 0

for number in range(1, 101):
    if number % 2 == 0:
        print(number)
        even_count += 1

print(f"Total Even Numbers: {even_count}")