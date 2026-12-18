class Student:
    def __init__(self, student_id, name, major, gpa):
        self.student_id, self.name, self.major, self.gpa = student_id, name, major, gpa

    def display_info(self):
        print(f'Student ID: {self.student_id}\nName: {self.name}\nMajor: {self.major}\nGPA: {self.gpa}')

    def is_honor_student(self):
        return self.gpa >= 3.5

# Test normal and boundary GPAs.
if __name__ == '__main__':
    for gpa, name, sid in [(3.8, 'Alice', 'S1001'), (3.5, 'Bob', 'S1002'), (3.49, 'Charlie', 'S1003')]:
        student = Student(sid, name, 'Computer Science', gpa)
        student.display_info()
        print('Honor Student:', student.is_honor_student(), '\n')
        assert student.is_honor_student() == (name != 'Charlie')
