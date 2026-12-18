class Employee:
    def __init__(self, employee_id, name, hourly_rate, hours_worked):
        if hourly_rate < 0 or hours_worked < 0:
            raise ValueError('Rate and hours cannot be negative.')
        self.employee_id, self.name = employee_id, name
        self.hourly_rate, self.hours_worked = hourly_rate, hours_worked

    def calculate_pay(self):
        # First 40 hours are regular; remaining hours earn overtime.
        return min(self.hours_worked, 40) * self.hourly_rate + max(self.hours_worked - 40, 0) * self.hourly_rate * 1.5

    def display_payroll(self):
        print(f'{self.employee_id} | {self.name} | {self.hours_worked} hours | Rate: ${self.hourly_rate:.2f} | Pay: ${self.calculate_pay():.2f}')

if __name__ == '__main__':
    for emp, expected in [(Employee('E1','Alice',20,45),950), (Employee('E2','Bob',20,40),800), (Employee('E3','Charlie',25,30),750)]:
        emp.display_payroll()
        assert emp.calculate_pay() == expected
