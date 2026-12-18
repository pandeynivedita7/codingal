class Product:
    def __init__(self, product_id, name, price, quantity):
        if not price >= 0 or not isinstance(quantity, int) or quantity < 0:
            raise ValueError('Invalid price or quantity.')
        self.product_id, self.name, self.price, self.quantity = product_id, name, price, quantity

    def calculate_inventory_value(self):
        return self.price * self.quantity

    def add_stock(self, amount):
        if not isinstance(amount, int) or amount < 0:
            raise ValueError('Stock change must be a nonnegative integer.')
        self.quantity += amount

    def sell_product(self, amount):
        # Validate before modifying inventory.
        if not isinstance(amount, int) or amount < 0 or amount > self.quantity:
            raise ValueError('Invalid sale or insufficient stock.')
        self.quantity -= amount

if __name__ == '__main__':
    a, b, c = Product('P1','Laptop',900,5), Product('P2','Mouse',25,10), Product('P3','Keyboard',60,2)
    a.add_stock(2); a.sell_product(1)
    b.sell_product(10)
    for p, amount in [(c,3),(c,-1)]:
        try: p.sell_product(amount)
        except ValueError as e: print('Rejected:', e)
        else: raise AssertionError('Invalid sale accepted')
    assert (a.quantity,b.quantity,c.quantity) == (6,0,2)
    for p in (a,b,c): print(f'{p.name}: {p.quantity} units, value ${p.calculate_inventory_value():.2f}')
