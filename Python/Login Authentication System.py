correct_username = "student"
correct_password = "Python123"

username = input("Enter username: ")
password = input("Enter password: ")

if username == correct_username:
    if password == correct_password:
        print("Login Successful")
    else:
        print("Incorrect Password")
else:
    print("Invalid Username")