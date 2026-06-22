"""
Examination Result Grading System
Python recreation of StudentApp.java / Student.java / ArrayList.java

Program flow, menu structure, validation rules and edit/undo/history
behaviour are kept identical to the original Java version. Java's
custom ArrayList class is not needed in Python (Python's built-in
list provides the same operations), so its logic has been folded
directly into this file using plain lists.

Data that used to be read from studentData.txt is now declared
directly in the program (see STUDENT_DATA below), so no file I/O
is required to run this program.
"""

# ---------------------------------------------------------------------------
# Student data (originally read from studentData.txt)
# Format per record: (StudentID, Name, Group, [BM, English, Science, History])
# ---------------------------------------------------------------------------
STUDENT_DATA = [
    ("20245", "Abu",       "Delima",   [81, 90, 22, 67]),
    ("20246", "Ali",       "Mutiara",  [90, 50, 70, 60]),
    ("20247", "Ahmad",     "Delima",   [60, 60, 65, 70]),
    ("20248", "Azmeer",    "Delima",   [80, 78, 85, 47]),
    ("20249", "Asyh",      "Zamrud",   [80, 70, 55, 40]),
    ("20255", "Badrul",    "Mutiara",  [80, 89, 90, 89]),
    ("20256", "Bakar",     "Mutiara",  [90, 99, 89, 65]),
    ("20257", "Budu",      "Zamrud",   [55, 65, 75, 45]),
    ("20258", "Cong",      "Mutiara",  [40, 41, 42, 43]),
    ("20259", "Mukmin",    "Delima",   [70, 77, 67, 86]),
    ("20265", "Masturina", "Delima",   [87, 97, 96, 95]),
    ("20266", "Putri",     "Zamrud",   [90, 90, 90, 90]),
    ("20267", "Amin",      "Mutiara",  [100, 100, 100, 100]),
    ("20268", "Hasbullah", "Zamrud",   [99, 88, 77, 66]),
    ("20269", "Dave",      "Delima",   [65, 63, 73, 85]),
    ("20275", "Ahlong",    "Delima",   [75, 86, 97, 56]),
    ("20276", "Meimei",    "Delima",   [76, 67, 76, 67]),
    ("20277", "Yaya",      "Zamrud",   [80, 80, 80, 80]),
    ("20278", "Sri",       "Mutiara",  [67, 87, 68, 97]),
    ("20279", "Tan",       "Delima",   [76, 86, 56, 76]),
    ("20214", "Farhah",    "Mutiara",  [80, 85, 90, 79]),
]


# ---------------------------------------------------------------------------
# Student class (recreated from Student.java)
# ---------------------------------------------------------------------------
class Student:
    def __init__(self, student_id, name, group, marks_list, avg_mark):
        self.student_id = student_id
        self.name = name
        self.group = group
        self.marks = marks_list          # list of 4 ints: BM, English, Science, History
        self.avg_mark = avg_mark

    # --- setters ---
    def set_student_id(self, student_id):
        self.student_id = student_id

    def set_name(self, name):
        self.name = name

    def set_group(self, group):
        self.group = group

    def set_mark(self, index, mark):
        self.marks[index] = mark

    def set_avg_mark(self, avg_mark):
        self.avg_mark = avg_mark

    # --- getters ---
    def get_student_id(self):
        return self.student_id

    def get_name(self):
        return self.name

    def get_group(self):
        return self.group

    def get_mark(self, index):
        return self.marks[index]

    def get_avg_mark(self):
        return self.avg_mark

    def __str__(self):
        return "| {:<10} | {:<50} | {:<8} | {:<13} | {:<8} | {:<8} | {:<8} | {:<13.2f} |".format(
            self.student_id, self.name, self.group,
            self.marks[0],   # Bahasa Melayu
            self.marks[1],   # English
            self.marks[2],   # Science
            self.marks[3],   # History
            self.avg_mark
        )


# ---------------------------------------------------------------------------
# Global state (mirrors the static fields in StudentApp.java)
# ---------------------------------------------------------------------------
menu_num = 0


# ---------------------------------------------------------------------------
# Build initial student list from STUDENT_DATA (replaces studentStarter())
# ---------------------------------------------------------------------------
def student_starter(stud_arr):
    for student_id, name, group, marks in STUDENT_DATA:
        marks_list = list(marks)  # copy
        avg_mark = calc_avg(marks_list)
        stud = Student(student_id, name, group, marks_list, avg_mark)
        stud_arr.append(stud)


# ---------------------------------------------------------------------------
# Menu
# ---------------------------------------------------------------------------
def menu():
    global menu_num
    print("MENU")
    print("1. Add Student")
    print("2. Search information")
    print("3. Filter information")
    print("4. Edit Student Details")
    print("5. Display Student details")
    menu_num = int(input("Enter Menu Number: "))
    return menu_num


# ---------------------------------------------------------------------------
# Calculate average mark
# ---------------------------------------------------------------------------
def calc_avg(marks_list):
    total = 0
    for m in marks_list:
        total += m
    return total / len(marks_list)


# ---------------------------------------------------------------------------
# Add new student data [INSERT]
# ---------------------------------------------------------------------------
def add_student(stud_arr):
    system = 'Y'
    while system in ('y', 'Y'):
        # Student ID
        print()
        student_id = input("Enter Student ID: ")

        duplicate_id = True
        while duplicate_id:
            duplicate_id = False
            for s in stud_arr:
                if s.get_student_id().lower() == student_id.lower():
                    duplicate_id = True
                    print("\nError: ID already exists. Please try again.")
                    student_id = input("Enter Student ID: ")
                    break

        while len(student_id) != 5:
            print("Error: Student ID invalid. Student ID should consists of only 5 digits.")
            student_id = input("Enter Student ID: ")

        # Student Name
        name = input("Enter Student Name: ")

        # Group
        group = None
        group_check = 0
        while group_check < 1 or group_check > 3:
            print("\nGroup")
            print("1. Delima")
            print("2. Mutiara")
            print("3. Zamrud")
            group_check = int(input("Enter Student Group [1/2/3]: "))

            if group_check == 1:
                group = "Delima"
            elif group_check == 2:
                group = "Mutiara"
            elif group_check == 3:
                group = "Zamrud"
            else:
                print("Error: Please only enter 1, 2 or 3 only.")

        # Subjects' marks
        subjects = ["Bahasa Melayu: ", "English: ", "Science: ", "History: "]
        marks_list = []

        print("\nEnter Subject Marks")
        for subj in subjects:
            mark = input(subj)
            while int(mark) < 0 or int(mark) > 100:
                print("Error: Please enter 0-100 only.")
                mark = input(subj)
            marks_list.append(int(mark))

        avg_mark = calc_avg(marks_list)

        # Insert student data to stud_arr
        stud = Student(student_id, name, group, marks_list, avg_mark)
        stud_arr.append(stud)
        print("Student added succesfully!\n")

        system = input("Enter 'Y' to add more student: ")
        system = system[0] if system else ''


# ---------------------------------------------------------------------------
# Check status
# ---------------------------------------------------------------------------
def check_status(index, stud_arr):
    if stud_arr[index].get_avg_mark() < 50:
        return "Fail"
    else:
        return "Pass"


# ---------------------------------------------------------------------------
# Search students information [SEARCHING]
# ---------------------------------------------------------------------------
def search(stud_arr):
    print("\nSearch Menu")
    print("0. Previous Page")
    print("1. Student ID")
    print("2. Name")
    print("3. Group")
    search_check = int(input("Enter Search Menu [0/1/2/3]: "))

    if search_check == 0:
        return

    elif search_check == 1:  # Search by Student ID
        system = 'Y'
        while system in ('y', 'Y'):
            found = False
            student_id = input("Enter Student ID: ")

            while len(student_id) != 5:
                print("Error: Student ID invalid. Student ID should consists of only 5 digits.")
                student_id = input("Enter Student ID: ")

            # Searching...
            print("-" * 160)
            print("                                                          Students' Details                                                    ")
            print("-" * 160)
            print("| {:<8} | {:<50} | {:<8} | {:<13} | {:<8} | {:<8} | {:<8} | {:<13} | {:<6} | ".format(
                "Student ID", "Name", "Group", "Bahasa Melayu", "English", "Science", "History", "Average Mark", "Status"))
            print("-" * 160)
            for z in range(len(stud_arr)):
                if stud_arr[z].get_student_id() == student_id:
                    found = True
                    print(str(stud_arr[z]), end="")
                    print(" {:<6} |  ".format(check_status(z, stud_arr)))
                    print("-" * 160)
                    break

            if not found:
                print("Alert: Student ID not found!")

            system = input("Enter 'Y' to continue searching: ")
            system = system[0] if system else ''

    elif search_check == 2:  # Search by name
        system = 'Y'
        while system in ('y', 'Y'):
            found = False
            print()
            name = input("Enter Student Name: ")

            # Searching...
            print("-" * 160)
            print("                                                          Students' Details                                                    ")
            print("-" * 160)
            print("| {:<8} | {:<50} | {:<8} | {:<13} | {:<8} | {:<8} | {:<8} | {:<13} | {:<6} | ".format(
                "Student ID", "Name", "Group", "Bahasa Melayu", "English", "Science", "History", "Average Mark", "Status"))
            print("-" * 160)
            for z in range(len(stud_arr)):
                if stud_arr[z].get_name().lower() == name.lower():
                    found = True
                    print(str(stud_arr[z]), end="")
                    print(" {:<6} |  ".format(check_status(z, stud_arr)))
                    print("-" * 160)

            if not found:
                print("Alert: Student Name not found!")

            system = input("Enter 'Y' to continue searching: ")
            system = system[0] if system else ''

    elif search_check == 3:  # Search by group
        system = 'Y'
        while system in ('y', 'Y'):
            found = False
            group = None
            group_check = 0
            while group_check < 1 or group_check > 3:
                print("\nGroup")
                print("1. Delima")
                print("2. Mutiara")
                print("3. Zamrud")
                group_check = int(input("Enter Group [1/2/3] to search: "))

                if group_check == 1:
                    group = "Delima"
                elif group_check == 2:
                    group = "Mutiara"
                elif group_check == 3:
                    group = "Zamrud"
                else:
                    print("Error: Please only enter 1, 2 or 3 only.")

            # Searching...
            for z in range(len(stud_arr)):
                if stud_arr[z].get_group() == group:
                    found = True
                    print(str(stud_arr[z]))

            if not found:
                print("Alert: Data not found!")

            system = input("Enter 'Y' to continue searching: ")
            system = system[0] if system else ''


# ---------------------------------------------------------------------------
# Filter students information [DELETION in original naming; really a view filter]
# ---------------------------------------------------------------------------
def filter_students(stud_arr):
    fail_list = []
    passed_list = []

    # Insert into corresponding list (Fail/Pass)
    for i in range(len(stud_arr)):
        s = stud_arr[i]
        status = check_status(i, stud_arr)
        if status == "Fail":
            fail_list.append(s)
        else:
            passed_list.append(s)

    system = 'Y'
    while system in ('y', 'Y'):
        print("\nFilter Type: ")
        print("0. Previous Page")
        print("1. Passed Student")
        print("2. Failed Student")
        choose = int(input("Choose type of filter: "))

        if choose == 0:
            return

        print("-" * 160)
        print("                                                          Students' Details                                                    ")
        print("-" * 160)
        print("| {:<8} | {:<50} | {:<8} | {:<13} | {:<8} | {:<8} | {:<8} | {:<13} | {:<6} | ".format(
            "Student ID", "Name", "Group", "Bahasa Melayu", "English", "Science", "History", "Average Mark", "Status"))
        print("-" * 160)

        if choose == 1:
            for s in passed_list:
                print(str(s), end="")
                print(" {:<6} |".format("Pass"))
            print("-" * 160)
        elif choose == 2:
            for s in fail_list:
                print(str(s), end="")
                print(" {:<6} |".format("Fail"))
            print("-" * 160)

        system = input("\nEnter 'Y' to continue: ")
        system = system[0] if system else ''


# ---------------------------------------------------------------------------
# Edit students' details [UPDATE]
# ---------------------------------------------------------------------------
def edit(stud_arr, edit_list, edit_type):
    print("\nEdit Menu")
    print("0. Previous Page")
    print("1. Edit Student Details")
    print("2. Edit History")
    edit_choice = int(input("Enter [1/2] to next menu: "))

    if edit_choice == 0:
        return

    elif edit_choice == 1:  # EDIT STUDENT DETAILS
        display(stud_arr)
        system = 'Y'
        while system in ('y', 'Y'):
            stud = None
            found = False
            while not found:
                student_id = input("\nEnter Student ID: ")

                while len(student_id) != 5:
                    print("Error: Student ID invalid. Student ID should consists of only 5 digits.")
                    student_id = input("Enter Student ID: ")

                # Searching...
                for z in range(len(stud_arr)):
                    if stud_arr[z].get_student_id() == student_id:
                        found = True
                        mark_copy = list(stud_arr[z].marks)
                        edit_list.append(Student(
                            stud_arr[z].get_student_id(),
                            stud_arr[z].get_name(),
                            stud_arr[z].get_group(),
                            mark_copy,
                            stud_arr[z].get_avg_mark()
                        ))
                        stud = stud_arr[z]
                        break

                if not found:
                    print("Alert: Student ID not found!")

            print("\nEdit Menu")
            print("1. Name")
            print("2. Group")
            print("3. Marks")
            edit_filter = int(input("Enter details to edit [1/2/3]: "))

            if edit_filter == 1:
                edit_type.append("1,0")  # Store edit type

                # Student Name
                print()
                name = input("Enter new Student Name: ")
                # (Original Java had a no-op duplicate-name check loop here;
                #  preserved behaviourally as a no-op.)

                stud.set_name(name)
                print("Alert: Student ID [" + stud.get_student_id() + "] - Name edited!")

            elif edit_filter == 2:
                edit_type.append("2,0")  # Store edit type
                group = stud.get_group()
                if group == "Delima":
                    group_display = 1
                elif group == "Mutiara":
                    group_display = 2
                else:
                    group_display = 3

                print("\nGroup")
                if group_display == 1:
                    print("1. Mutiara")
                    print("2. Zamrud")
                    group_1, group_2 = "Mutiara", "Zamrud"
                elif group_display == 2:
                    print("1. Delima")
                    print("2. Zamrud")
                    group_1, group_2 = "Delima", "Zamrud"
                else:
                    print("1. Delima")
                    print("2. Mutiara")
                    group_1, group_2 = "Mutiara", "Zamrud"

                group_check = 0
                new_group = None
                while group_check < 1 or group_check > 2:
                    group_check = int(input("Enter Student Group [1/2]: "))
                    if group_check == 1:
                        new_group = group_1
                    elif group_check == 2:
                        new_group = group_2
                    else:
                        print("Error: Please only enter 1 or 2 only.")

                stud.set_group(new_group)
                print("Alert: Student ID [" + stud.get_student_id() + "] - Group edited!")

            elif edit_filter == 3:
                edit_subject = 0
                while edit_subject < 1 or edit_subject > 4:
                    print("\n1. Bahasa Melayu")
                    print("2. English")
                    print("3. Science")
                    print("4. History")
                    edit_subject = int(input("Enter subject's mark to be edit: "))

                    print("\n--Current Mark-- ")
                    if edit_subject == 1:
                        print("Bahasa Melayu: " + str(stud.get_mark(edit_subject - 1)))
                    elif edit_subject == 2:
                        print("English: " + str(stud.get_mark(edit_subject - 1)))
                    elif edit_subject == 3:
                        print("Science: " + str(stud.get_mark(edit_subject - 1)))
                    elif edit_subject == 4:
                        print("History: " + str(stud.get_mark(edit_subject - 1)))
                    else:
                        print("Error: Please only enter 1 - 4 only.")

                # Store edit type
                edit_type.append("3," + str(edit_subject - 1))

                # New mark
                mark = int(input("Enter new mark: "))
                while mark < 0 or mark > 100:
                    print("Error: Please enter 0-100 only.", end="")
                    mark = int(input("Enter new mark: "))

                stud.set_mark(edit_subject - 1, mark)

                marks_list = [stud.get_mark(i) for i in range(4)]
                avg_mark = calc_avg(marks_list)
                stud.set_avg_mark(avg_mark)
                print("\nAlert: Student ID [" + stud.get_student_id() + "] - mark edited and average mark updated!\n")

            print("\n1. Undo Edit")
            print("2. Continue")
            edit_num = int(input("Enter [1/2]: "))

            if edit_num == 1:
                index = stud_arr.index(stud)
                undo_student = edit_list.pop()
                stud_arr[index] = undo_student
                print("Undo successful!")
                system = 'N'
            elif edit_num == 2:
                system = input("Enter 'Y' to continue editing: ")
                system = system[0] if system else ''

    elif edit_choice == 2:  # EDIT HISTORY
        stud = None
        for z in range(len(edit_list)):
            edit_text = edit_type[z].split(",")
            edit_num = int(edit_text[0])
            edit_subject = int(edit_text[1])
            edit_stud = edit_list[z]

            # Search for edited students' latest details
            for x in range(len(stud_arr)):
                if edit_stud.get_student_id() == stud_arr[x].get_student_id():
                    stud = stud_arr[x]  # Lock index
                    break

            if edit_num == 1:  # Edit Type: Name
                print("+--------+------------+------------+----------------------+----------------------+")
                print("| {:<6} | {:<10} | {:<10} | {:<20} | {:<20} |".format("EditID", "StudentID", "Edit Type", "Old Name", "New Name"))
                print("+--------+------------+------------+----------------------+----------------------+")
                print("| {:<6} | {:<10} | {:<10} | {:<20} | {:<20} |".format(z + 1, stud.get_student_id(), "Name", edit_stud.get_name(), stud.get_name()))
                print("+--------+------------+------------+----------------------+----------------------+")

            elif edit_num == 2:  # Edit Type: Group
                print("+--------+------------+------------+----------------------+----------------------+")
                print("| {:<6} | {:<10} | {:<10} | {:<20} | {:<20} |".format("EditID", "StudentID", "Edit Type", "Old Group", "New Group"))
                print("+--------+------------+------------+----------------------+----------------------+")
                print("| {:<6} | {:<10} | {:<10} | {:<20} | {:<20} |".format(z + 1, stud.get_student_id(), "Group", edit_stud.get_group(), stud.get_group()))
                print("+--------+------------+------------+----------------------+----------------------+")

            elif edit_num == 3:  # Edit Type: Mark
                print("+--------+------------+------------+------------------+------------+-------------+")
                print("| {:<6} | {:<10} | {:<10} | {:<16} | {:<10} | {:<10} |".format("EditID", "StudentID", "Edit Type", "Subject", "Old Mark", "New Mark"))
                print("+--------+------------+------------+------------------+------------+-------------+")

                if edit_subject == 0:
                    subject = "Bahasa Melayu"
                elif edit_subject == 1:
                    subject = "English"
                elif edit_subject == 2:
                    subject = "Science"
                else:
                    subject = "History"

                print("| {:<6} | {:<10} | {:<10} | {:<16} | {:<10} | {:<10} |".format(
                    z + 1, stud.get_student_id(), "Mark", subject, edit_stud.get_mark(edit_subject), stud.get_mark(edit_subject)))
                print("+--------+------------+------------+------------------+------------+-------------+")

        # Restore original data
        edit_num = int(input("Enter Edit ID to restore previous data [0 to Continue]: "))

        if edit_num != 0:
            found = False
            for j in range(len(stud_arr)):
                found = False
                if edit_list[edit_num - 1].get_student_id() == stud_arr[j].get_student_id():
                    found = True
                    stud_arr[j] = edit_list.pop(edit_num - 1)
                    break

            if found:
                print("Edit ID [" + str(edit_num) + "] restored!")
        else:
            return


# ---------------------------------------------------------------------------
# Display all students' data [TRAVERSE]
# ---------------------------------------------------------------------------
def display(stud_arr):
    print("-" * 160)
    print("                                                          Students' Details                                                    ")
    print("-" * 160)
    print("| {:<8} | {:<50} | {:<8} | {:<13} | {:<8} | {:<8} | {:<8} | {:<13} | {:<6} | ".format(
        "Student ID", "Name", "Group", "Bahasa Melayu", "English", "Science", "History", "Average Mark", "Status"))
    print("-" * 160)

    for x in range(len(stud_arr)):
        print(str(stud_arr[x]), end="")
        print(" {:<6} |  ".format(check_status(x, stud_arr)))

    print("-" * 160)


# ---------------------------------------------------------------------------
# Main
# ---------------------------------------------------------------------------
def main():
    stud_arr = []     # Primary List
    edit_list = []     # List after edit
    edit_type = []     # Type of edit made list

    student_starter(stud_arr)
    menu_choice = menu()

    while True:
        if menu_choice == 1:
            add_student(stud_arr)
        elif menu_choice == 2:
            search(stud_arr)
        elif menu_choice == 3:
            filter_students(stud_arr)
        elif menu_choice == 4:
            edit(stud_arr, edit_list, edit_type)
        elif menu_choice == 5:
            display(stud_arr)
            input("Press 'Enter' To Continue: ")
        else:
            print("Thank you for using Examination Result Grading System <3")

        print()
        menu_choice = menu()

        if not (1 <= menu_choice <= 5):
            break


if __name__ == "__main__":
    main()
