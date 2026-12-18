def calculate_average(scores):
    """Calculate and return the average of a list of grades."""
    return sum(scores) / len(scores)


def determine_status(average):
    """Return Pass if the average is 60 or higher; otherwise return Fail."""
    if average >= 60:
        return "Pass"
    else:
        return "Fail"

# dict{Key:value}
# Get three valid grades from the user
scores = []

for i in range(1, 4):
    while True:
        try:
            grade = float(input(f"Enter grade {i}: "))

            if 0 <= grade <= 100:
                scores.append(grade)
                break
            else:
                print("Invalid grade. Please enter a grade between 0 and 100.")

        except ValueError:
            print("Invalid input. Please enter a numerical grade.")


# Call the functions
average = calculate_average(scores)
status = determine_status(average)

# Display results
print(f"Student Average: {average:.2f}")
print(f"Course Status: {status}")