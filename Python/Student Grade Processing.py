
grades = [85, 90, -1, 78, 110, 92, 80, 95]

print("Grades:", grades)

total = 0
count = 0

for grade in grades:
    if grade < 0 or grade > 100:
        print("Skipping invalid grade:", grade)
        continue

    total += grade
    count += 1

if count > 0:
    average = total / count
    print("Valid grades:", count)
    print("Average:", round(average, 2))
else:
    print("No valid grades exist.")
