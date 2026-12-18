courses = [
    " CIS 41A ",
    "cis 35a",
    "MATH 1A",
    "CIS 41A",
    "ENG 1A",
    "cis 35a",
    "CIS 22C",
    "MATH 1A"
]
def clean_courses(courses):
    """Clean course names, remove duplicates, and find CIS courses."""
    
    # Remove spaces, standardize capitalization, and remove duplicates
    unique_courses = {
        course.strip().upper()
        for course in courses
    }
    # dict {key: value}
    # list[]
    # set {}
    # tuple ()
    cis_courses = {
        course
        for course in unique_courses
        if course.startswith("CIS")
    }
    return unique_courses, cis_courses
unique_courses, cis_courses = clean_courses(courses)

# Display results in sorted order
print("Original Courses:")
print(courses)

print("\nUnique Courses:")
print(sorted(unique_courses))

print("\nCIS Courses:")
print(sorted(cis_courses))

print("\nTotal Unique Courses:", len(unique_courses))
print("Total CIS Courses:", len(cis_courses))
