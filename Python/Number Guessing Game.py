secret_number = 7
attempts = 0

while attempts < 5:

    guess = int(input("Guess a number (1-10): "))

    if guess < 1 or guess > 10:
        print("Invalid Guess")
        continue

    attempts += 1

    if guess > secret_number:
        print("Too High")
    elif guess < secret_number:
        print("Too Low")
    else:
        print("Congratulations!")
        print(f"You guessed the number in {attempts} attempts.")
        break

else:
    print("Game Over")