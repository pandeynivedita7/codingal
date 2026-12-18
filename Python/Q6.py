class Book:
    def __init__(self, isbn, title, author, availability=True):
        self.isbn, self.title, self.author, self.availability = isbn, title, author, availability

class Library:
    def __init__(self):
        self.books = []

    def add_book(self, book):
        self.books.append(book)

    def find_book(self, isbn):
        return next((b for b in self.books if b.isbn == isbn), None)

    def borrow_book(self, isbn):
        book = self.find_book(isbn)
        if book is None or not book.availability: raise ValueError('Book missing or already borrowed.')
        book.availability = False
        print('Borrowed:', book.title)

    def return_book(self, isbn):
        book = self.find_book(isbn)
        if book is None or book.availability: raise ValueError('Book missing or not borrowed.')
        book.availability = True
        print('Returned:', book.title)

    def display_available_books(self):
        print('Available books:')
        for book in self.books:
            if book.availability: print(book.isbn, book.title, book.author)

if __name__ == '__main__':
    library = Library()
    for book in [Book('1','Python Basics','A. Lee'),Book('2','Data Science','B. Kim'),Book('3','Networks','C. Ray'),Book('4','Algorithms','D. Chen')]: library.add_book(book)
    library.borrow_book('1'); assert not library.find_book('1').availability
    try: library.borrow_book('1')
    except ValueError as e: print('Rejected:',e)
    else: raise AssertionError('Duplicate borrowing accepted')
    library.return_book('1'); assert library.find_book('1').availability
    library.display_available_books()
