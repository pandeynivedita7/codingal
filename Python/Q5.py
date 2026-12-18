class Car:
    def __init__(self, brand, model, year, daily_rental_rate, availability=True):
        self.brand, self.model, self.year = brand, model, year
        self.daily_rental_rate, self.availability = daily_rental_rate, availability

    def calculate_rental_cost(self, days):
        if not isinstance(days, int) or days <= 0: raise ValueError('Days must be a positive integer.')
        return days * self.daily_rental_rate

    def rent_car(self, days):
        cost = self.calculate_rental_cost(days)
        if not self.availability: raise ValueError('Car unavailable.')
        self.availability = False
        return cost

    def return_car(self):
        self.availability = True

if __name__ == '__main__':
    a,b,c = Car('Toyota','Corolla',2023,50), Car('Honda','Civic',2024,60), Car('Ford','Focus',2022,40)
    cost = a.rent_car(3); print(f'{a.model}: ${cost:.2f}'); assert cost == 150
    for car, days in [(a,1),(b,0)]:
        try: car.rent_car(days)
        except ValueError as e: print('Rejected:',e)
        else: raise AssertionError('Invalid rental accepted')
    a.return_car(); assert a.availability; print('Corolla returned.')
    cost = c.rent_car(1); assert cost == 40; print(f'{c.model}: ${cost:.2f}')
    c.return_car(); assert c.availability
