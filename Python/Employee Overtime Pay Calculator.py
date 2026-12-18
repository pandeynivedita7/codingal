hours_worked = float(input("Enter hours worked: "))
hourly_rate = float(input("Enter hourly rate: "))

if hours_worked < 0 or hourly_rate < 0:
    print("Invalid Input")
else:
    if hours_worked <= 40:
        regular_pay = hours_worked * hourly_rate
        total_pay = regular_pay
    else:
        regular_pay = 40 * hourly_rate
        overtime_hours = hours_worked - 40
        overtime_pay = overtime_hours * hourly_rate * 1.5
        total_pay = regular_pay + overtime_pay

    print(f"Total Weekly Pay: ${total_pay:.2f}")