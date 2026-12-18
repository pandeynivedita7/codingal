# Single quotes
name = 'Nivedita'

# Double quotes
city = "Pune"

# Triple quotes
message = """Python is easy to learn.
Python is powerful.
Python is popular."""

print(name)
print(city)
print(message)

name = "PYTHON"

print(name[0])
print(name[1])
print(name[2])
print(name[3])
print(name[4])
print(name[5])
print(name[-1])

name = "PYTHON"

print(name[-1])  # N
print(name[-2])  # O
print(name[-3])  # H
#string[start:end]

word = "PYTHON"

print(word[0:3])#PYT

word = "PYTHON"

print(word[1:4])   # YTH
print(word[2:5])   # THO
print(word[:3])    # PYT
print(word[3:6])   # HON
print(word[:6])    # PYTHON

print(name[::-1])  # NOHTYP

word = "PYTHON"

print(word[::1])#PYTHON
print(word[::2])#PTO


# methods of string
name = "python"

print(name.upper())
name = "PYTHON"

print(name.lower())

name = "python programming"

print(name.capitalize())#Python programming

sentence = "python programming language"

print(sentence.title())#Python Programming Language

name = "   Nivedita   "

print(name)
print(name.strip())


message = "I like Java"

new_message = message.replace("Java", "Python")

print(new_message)


word = "Python"

print(word.find("t"))#4

print(word.find("z"))#-1

word = "banana"

print(word.count("a"))#3

name = "Python Programming"

print(name.startswith("Python"))#True
print(name.startswith("Java"))#False

filename = "student.py"

print(filename.endswith(".py"))
print(filename.endswith(".java"))

sentence = "Python is easy"

words = sentence.split()

print(words)#['Python', 'is', 'easy']

words = ["Python", "is", "easy"]

sentence = " ".join(words)

print(sentence)#Python is easy
# Built-in functions

name = "Python"

print(len(name))

word = "Python"

print(max(word))#

word = "Python"

print(min(word))#


word = "python"

print(sorted(word))#['h', 'n', 'o', 'p', 't', 'y']






