from math import isfinite
class BankAccount:
    def __init__(self, account_number, account_holder, balance):
        if not isfinite(balance) or balance < 0: raise ValueError('Invalid starting balance.')
        self.account_number, self.account_holder = account_number, account_holder
        self._balance = balance

    @property
    def balance(self):
        return self._balance

    def deposit(self, amount):
        if not isfinite(amount) or amount <= 0: raise ValueError('Amount must be positive and finite.')
        self._balance += amount

    def withdraw(self, amount):
        if not isfinite(amount) or amount <= 0 or amount > self._balance: raise ValueError('Invalid withdrawal or insufficient funds.')
        self._balance -= amount

if __name__ == '__main__':
    a, b = BankAccount('A1','Alice',500), BankAccount('A2','Bob',100)
    print(f'Account Holder: {a.account_holder}\nInitial Balance: ${a.balance:.2f}')
    a.deposit(200); print('Deposit: $200.00')
    a.withdraw(100); print('Withdrawal: $100.00')
    for action, amount in [(b.withdraw,101),(b.deposit,0)]:
        try: action(amount)
        except ValueError as e: print('Rejected:',e)
        else: raise AssertionError('Invalid transaction accepted')
    b.withdraw(100)
    assert a.balance == 600 and b.balance == 0
    print(f'Final Balance: ${a.balance:.2f}\nBob: ${b.balance:.2f}')
