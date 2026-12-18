
score = float(input("Enter exam score: "))

if score < 0 or score > 100:
    print("Invalid Score")
elif score >= 90:
    print("Letter Grade: A")
elif score >= 80:
    print("Letter Grade: B")
elif score >= 70:
    print("Letter Grade: C")
elif score >= 60:
    print("Letter Grade: D")
else:
    print("Letter Grade: F")