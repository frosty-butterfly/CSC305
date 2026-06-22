import java.util.*;
import java.io.*;
public class StudentApp {
    private static String studentID, name, group, markStr;
    private static String[] markSplit;
    private static char system;
    private static double avgMark;
    private static int totalStud = 0, menuNum = 0, groupCheck = 0, filter = 0;
    private static Scanner input = new Scanner(System.in);

    //Student data that used to be read from studentData.txt.
    //Format per record (matches the old file's columns):
    //{ StudentID, Name, Group, "BM,English,Science,History" }
    private static String[][] STUDENT_DATA = {
        {"20245", "Abu",       "Delima",  "81,90,22,67"},
        {"20246", "Ali",       "Mutiara", "90,50,70,60"},
        {"20247", "Ahmad",     "Delima",  "60,60,65,70"},
        {"20248", "Azmeer",    "Delima",  "80,78,85,47"},
        {"20249", "Asyh",      "Zamrud",  "80,70,55,40"},
        {"20255", "Badrul",    "Mutiara", "80,89,90,89"},
        {"20256", "Bakar",     "Mutiara", "90,99,89,65"},
        {"20257", "Budu",      "Zamrud",  "55,65,75,45"},
        {"20258", "Cong",      "Mutiara", "40,41,42,43"},
        {"20259", "Mukmin",    "Delima",  "70,77,67,86"},
        {"20265", "Masturina", "Delima",  "87,97,96,95"},
        {"20266", "Putri",     "Zamrud",  "90,90,90,90"},
        {"20267", "Amin",      "Mutiara", "100,100,100,100"},
        {"20268", "Hasbullah", "Zamrud",  "99,88,77,66"},
        {"20269", "Dave",      "Delima",  "65,63,73,85"},
        {"20275", "Ahlong",    "Delima",  "75,86,97,56"},
        {"20276", "Meimei",    "Delima",  "76,67,76,67"},
        {"20277", "Yaya",      "Zamrud",  "80,80,80,80"},
        {"20278", "Sri",       "Mutiara", "67,87,68,97"},
        {"20279", "Tan",       "Delima",  "76,86,56,76"},
        {"20214", "Farhah",    "Mutiara", "80,85,90,79"}
    };

    //Build initial student list from STUDENT_DATA [no file I/O needed]
    public static void studentStarter (ArrayList <Student> studArr) {
        for (int i = 0; i < STUDENT_DATA.length; i++) {
            studentID = STUDENT_DATA[i][0];
            name = STUDENT_DATA[i][1];
            group = STUDENT_DATA[i][2];
            markStr = STUDENT_DATA[i][3];
            String[] markSplit = markStr.split(",");

            ArrayList <Integer> marksList = new ArrayList<>();

            avgMark = 0;
            avgMark = calcAvg(marksList, markSplit);
            Student stud = new Student(studentID, name, group, marksList, avgMark);

            studArr.add(stud);
        }
    }
    
    //Menu
    public static int menu() {
        System.out.println("MENU");
        System.out.println("1. Add Student");
        System.out.println("2. Search information");
        System.out.println("3. Filter information");
        System.out.println("4. Edit Student Details");
        System.out.print("5. Display Student details\n");
        System.out.print("Enter Menu Number: ");
        menuNum = input.nextInt();
        input.nextLine();

        return menuNum;
    }

    //Calculate student avgMark
    public static double calcAvg(ArrayList<Integer> marksList, String[] markSplit) {
        for (int x = 0; x < markSplit.length; x++) {
            avgMark = avgMark + Integer.parseInt(markSplit[x]);
            marksList.add(Integer.parseInt(markSplit[x]));
        }
            avgMark = avgMark/markSplit.length;
            return avgMark;
    }

    //Add new student data. [INSERT]
    public static void addStudent(ArrayList <Student> studArr) {
        do {
            String mark; 
            boolean duplicateID = false;

            //Student ID
            System.out.print("\nEnter Student ID: ");
            studentID = input.nextLine();   

            do {
                duplicateID = false;
                for (int x = 0; x < studArr.size(); x++) {
                    if (studArr.get(x).getStudentID().equalsIgnoreCase(studentID)) {
                        duplicateID = true;
                        System.out.println("\nError: ID already exists. Please try again.");
                        System.out.print("Enter Student ID: ");
                        studentID = input.nextLine();
                        break;
                    }
                }
            } while (duplicateID);
            
            while (studentID.length() > 5 || studentID.length() < 5) {
                System.out.println("Error: Student ID invalid. Student ID should consists of only 5 digits.");
                System.out.print("Enter Student ID: ");
                studentID = input.nextLine();
            } 
            
            //Student Name
            System.out.print("Enter Student Name: ");
            name = input.nextLine();

            //Group
            do {  
                System.out.println("\nGroup");
                System.out.println("1. Delima");
                System.out.println("2. Mutiara");
                System.out.println("3. Zamrud");
                System.out.print("Enter Student Group [1/2/3]: ");
                groupCheck =  input.nextInt();
                input.nextLine();

                switch (groupCheck) {
                    case 1: group = "Delima";
                            break;
                    case 2: group = "Mutiara";
                            break;
                    case 3: group = "Zamrud";
                            break;
                    default: System.out.println("Error: Please only enter 1, 2 or 3 only.");
                }
            } while (groupCheck < 1 || groupCheck > 3);

            //Subjects' mark
            String[] subjects = {"Bahasa Melayu: ", "English: ", "Science: ", "History: "};
            String[] markSplit = new String[subjects.length];

            System.out.println("\nEnter Subject Marks");
                for (int far = 0; far < subjects.length; far++) {
                    System.out.print(subjects[far]);
                    mark = input.nextLine();
                    markSplit[far] = mark;
                    
                    //If marks over 100 or less than 0
                    while (Integer.parseInt(mark) < 0 || Integer.parseInt(mark) > 100) { 
                        System.out.println("Error: Please enter 0-100 only.");
                        System.out.print(subjects[far]);
                        mark = input.nextLine();
                        markSplit[far] = mark;                 
                    }

                }
            
            //ArrayList to store student's marks
            ArrayList <Integer> marksList = new ArrayList<>();
            avgMark = 0;
            avgMark = calcAvg(marksList, markSplit);

            //Insert student data to studArr
            Student stud = new Student(studentID, name, group, marksList, avgMark);                                    
            studArr.add(stud);
            System.out.println("Student added succesfully!\n");
            
            System.out.print("Enter 'Y' to add more student: ");
            system = input.next().charAt(0);
            input.nextLine();

        } while (system == 'y' || system == 'Y');
    }
    
    //Search students information [SEARCHING]
    public static void search(ArrayList <Student> studArr) {
        system = 'y';
        boolean found;
        System.out.println("\nSearch Menu");
        System.out.println("0. Previous Page");
        System.out.println("1. Student ID");
        System.out.println("2. Name");
        System.out.println("3. Group");
        System.out.print("Enter Search Menu [0/1/2/3]: ");
        int searchCheck =  input.nextInt();
        input.nextLine();

        switch (searchCheck) {
            case 0: break;
            case 1: //Search by Student ID
                    do {
                        found = false;
                        System.out.print("Enter Student ID: ");
                        studentID = input.nextLine();
        
                        while (studentID.length() != 5) {
                            System.out.println("Error: Student ID invalid. Student ID should consists of only 5 digits.");
                            System.out.println("Enter Student ID: ");
                            studentID = input.nextLine();
                        } 

                        //Searching...
                        System.out.printf("--------------------------------------------------------------------------------------------------------------------------------------------------------%n");
                        System.out.printf("                                                          Students' Details                                                    %n");
                        System.out.printf("--------------------------------------------------------------------------------------------------------------------------------------------------------%n");
                        System.out.printf("| %-8s | %-50s | %-8s | %-13s | %-8s | %-8s | %-8s | %-13s | %-6s | %n", "Student ID", "Name", "Group", "Bahasa Melayu", "English", "Science", "History", "Average Mark", "Status");
                        System.out.printf("--------------------------------------------------------------------------------------------------------------------------------------------------------%n");
                        for (int z = 0; z < studArr.size(); z++) {
                            if (studArr.get(z).getStudentID().equals(studentID)) {
                                found = true;
                                System.out.print(studArr.get(z).toString());
                                System.out.printf(" %-6s |  %n", checkStatus(z, studArr));
                                System.out.printf("--------------------------------------------------------------------------------------------------------------------------------------------------------%n");
                                break;
                            }
                        }

                        if (found == false) {
                            System.out.println("Alert: Student ID not found!");
                        }

                        System.out.print("Enter 'Y' to continue searching: ");
                        system = input.next().charAt(0);
                        input.nextLine();

                    } while (system == 'y' || system == 'Y');
                    break;

            case 2: //Search by name
                    do {
                        found = false;                                                                   
                        System.out.print("\nEnter Student Name: ");
                        name = input.nextLine();

                        //Searching...
                        System.out.printf("--------------------------------------------------------------------------------------------------------------------------------------------------------%n");
                        System.out.printf("                                                          Students' Details                                                    %n");
                        System.out.printf("--------------------------------------------------------------------------------------------------------------------------------------------------------%n");
                        System.out.printf("| %-8s | %-50s | %-8s | %-13s | %-8s | %-8s | %-8s | %-13s | %-6s | %n", "Student ID", "Name", "Group", "Bahasa Melayu", "English", "Science", "History", "Average Mark", "Status");
                        System.out.printf("--------------------------------------------------------------------------------------------------------------------------------------------------------%n");
                        for (int z = 0; z < studArr.size(); z++) {
                            if (studArr.get(z).getName().equalsIgnoreCase(name)) {
                                found = true;
                                System.out.print(studArr.get(z).toString());
                                System.out.printf(" %-6s |  %n", checkStatus(z, studArr));
                                System.out.printf("--------------------------------------------------------------------------------------------------------------------------------------------------------%n");
                            }
                        }

                        //Checker
                        if (found == false) {
                            System.out.println("Alert: Student Name not found!");
                        }
                    
                        System.out.print("Enter 'Y' to continue searching: ");
                        system = input.next().charAt(0);
                        input.nextLine();

                    } while (system == 'y' || system == 'Y');
                    break;
            case 3: //Search by group
                    do {
                        found = false;
                        do {
                            System.out.println("\nGroup");
                            System.out.println("1. Delima");
                            System.out.println("2. Mutiara");
                            System.out.println("3. Zamrud");
                            System.out.print("Enter Group [1/2/3] to search: ");
                            groupCheck =  input.nextInt();

                            switch (groupCheck) {
                                case 1: group = "Delima";
                                        break;
                                case 2: group = "Mutiara";
                                        break;
                                case 3: group = "Zamrud";
                                        break;
                                default: System.out.println("Error: Please only enter 1, 2 or 3 only.");
                            }
                        } while (groupCheck < 1 || groupCheck > 3);
                    
                        //Searching...
                        for (int z = 0; z < studArr.size(); z++) {
                            if (studArr.get(z).getGroup().equals(group)) {
                                found = true;
                                System.out.println(studArr.get(z).toString());
                            }
                        }

                        //Checker
                        if (found == false) {
                            System.out.println("Alert: Data not found!");
                        }
                    
                        System.out.print("Enter 'Y' to continue searching: ");
                        system = input.next().charAt(0);
                        input.nextLine();

                    } while (system == 'y' || system == 'Y');
                    break;
        }
    }

    //Check Status
    public static String checkStatus(int index, ArrayList <Student> studArr) {
        if (studArr.get(index).getavgMark() < 50) {
            return "Fail";
        } else {
            return "Pass";
        }
    }

    //Filter students information [DELETION]
    public static void filter(ArrayList <Student> studArr) {
        ArrayList <Student> failList = new ArrayList <Student>();
        ArrayList <Student> passedList = new ArrayList <Student>();
        Student s;

        //Insert into corresponding list (Fail/Pass)
        for (int i = 0; i < studArr.size(); i++) {
            s = studArr.get(i);
            String status = checkStatus(i, studArr); //Check Status

            if(status.equals("Fail")) {
                failList.add(s);
            } else {
                passedList.add(s);
            }
        }

        do {
            System.out.println("\nFilter Type: ");
            System.out.println("0. Previous Page");
            System.out.println("1. Passed Student");
            System.out.println("2. Failed Student");
            System.out.print("Choose type of filter: ");
            int choose = input.nextInt();
            input.nextLine();

            if (choose == 0) {
                return;
            }

            System.out.printf("--------------------------------------------------------------------------------------------------------------------------------------------------------%n");
            System.out.printf("                                                          Students' Details                                                    %n");
            System.out.printf("--------------------------------------------------------------------------------------------------------------------------------------------------------%n");
            System.out.printf("| %-8s | %-50s | %-8s | %-13s | %-8s | %-8s | %-8s | %-13s | %-6s | %n", "Student ID", "Name", "Group", "Bahasa Melayu", "English", "Science", "History", "Average Mark", "Status");
            System.out.printf("--------------------------------------------------------------------------------------------------------------------------------------------------------%n");


                switch (choose) {
                    case 1: 
                            for (int x = 0; x < passedList.size(); x++) {
                                s = passedList.get(x);
                                System.out.print(s.toString()); 
                                System.out.printf(" %-6s |%n", "Pass");
                            }
                            System.out.printf("--------------------------------------------------------------------------------------------------------------------------------------------------------%n");
                            break;
                    case 2:
                            for (int x = 0; x < failList.size(); x++) {
                                s = failList.get(x);
                                System.out.print(s.toString()); 
                                System.out.printf(" %-6s |%n", "Fail");
                            }
                            System.out.printf("--------------------------------------------------------------------------------------------------------------------------------------------------------%n");
                            break;
            }
            

            System.out.print("\nEnter 'Y' to continue: ");
            system = input.next().charAt(0);
        } while (system == 'y' || system == 'Y');
    }

    //Edit students' details [UPDATE]
    public static void edit(ArrayList <Student> studArr, ArrayList <Student> editList, ArrayList <String> editType) {
        boolean found = false, duplicateID = false;
        int editSubject = 0, editNum = 0, groupDisplay = 0, edit;
        Student stud = null, editStud = null;
        String group = null, group_1 = null, group_2 = null, subject = null;

        System.out.println("\nEdit Menu");   
        System.out.println("0. Previous Page");
        System.out.println("1. Edit Student Details");
        System.out.println("2. Edit History");
        System.out.print("Enter [1/2] to next menu: ");
        edit = input.nextInt();
        input.nextLine();

        switch (edit) {
            case 0: return;
            case 1: //EDIT STUDENT DETAILS
                    display(studArr);
                    do {
                        
                        do {
                            System.out.print("\nEnter Student ID: ");
                            studentID = input.nextLine();

                            while (studentID.length() != 5) {
                                System.out.println("Error: Student ID invalid. Student ID should consists of only 5 digits.");
                                System.out.println("Enter Student ID: ");
                                studentID = input.nextLine();
                            }   

                            //Searching...
                            for (int z = 0; z < studArr.size(); z++) {
                                ArrayList<Integer> markCopy = new ArrayList<>();
                                if (studArr.get(z).getStudentID().equals(studentID)) {
                                    found = true;
                                    
                                    //Copy student's marks
                                    for (int i = 0; i < 4; i++) {
                                        markCopy.add(studArr.get(z).getMark(i));
                                    }

                                    editList.add(new Student(
                                    studArr.get(z).getStudentID(),
                                    studArr.get(z).getName(),
                                    studArr.get(z).getGroup(),
                                    markCopy,
                                    studArr.get(z).getavgMark() ));

                                    stud = studArr.get(z);
                                    break;
                                }
                            }

                            if (found == false) {
                                System.out.println("Alert: Student ID not found!");
                            }
                        
                        } while (found == false);

                        System.out.println("\nEdit Menu");    
                        //System.out.println("1. Student ID");
                        System.out.println("1. Name");
                        System.out.println("2. Group");
                        System.out.println("3. Marks");
                        System.out.print("Enter details to edit [1/2/3]: ");
                        filter = input.nextInt();
                        input.nextLine();

                        switch (filter) {
                            case 1: 
                                    editType.add("1,0"); //Store edit type

                                    //Student Name
                                    System.out.print("\nEnter new Student Name: ");
                                    name = input.nextLine();

                                    while (duplicateID == true) {
                                        duplicateID = false;
                                        if (name.equals(stud.getName())); {
                                            duplicateID = true;
                                            System.out.println("\nError: new Name has to be different. Please try again.");
                                            System.out.print("Enter new Student Name: ");
                                            name = input.nextLine();
                                        }
                                    }
                                    
                                    stud.setName(name);
                                    System.out.println("Alert: Student ID [" + stud.getStudentID() + "] - Name edited!");
                                    break;

                            case 2: 
                                    editType.add("2,0"); //Store edit type
                                    group = stud.getGroup();
                                    if (group.equals("Delima")) {
                                        groupDisplay = 1;
                                    } else if (group.equals("Mutiara")) {
                                        groupDisplay = 2;
                                    } else {
                                        groupDisplay = 3;
                                    }

                                        System.out.println("\nGroup");
                                        switch (groupDisplay) {
                                            case 1: System.out.println("1. Mutiara");
                                                    System.out.println("2. Zamrud");
                                                    group_1 = "Mutiara";
                                                    group_2 = "Zamrud";
                                                    break;
                                            case 2: System.out.println("1. Delima");
                                                    System.out.println("2. Zamrud");
                                                    group_1 = "Delima";
                                                    group_2 = "Zamrud";
                                                    break;
                                            case 3: System.out.println("1. Delima");
                                                    System.out.println("2. Mutiara");
                                                    group_1 = "Mutiara";
                                                    group_2 = "Zamrud";
                                                    break;
                                        }

                                        do {
                                            System.out.print("Enter Student Group [1/2]: ");
                                            groupCheck =  input.nextInt();
                                            input.nextLine();

                                            switch (groupCheck) {
                                                case 1: group = group_1;
                                                        break;
                                                case 2: group = group_2;
                                                        break;
                                                default: System.out.println("Error: Please only enter 1 or 2 only.");
                                            }
                                        } while (groupCheck < 1 || groupCheck > 2);
                                            stud.setGroup(group);
                                            System.out.println("Alert: Student ID [" + stud.getStudentID() + "] - Group edited!");
                                    break;

                            case 3: 
                                    //Subjects' mark
                                    int mark;
                                    do {
                                        System.out.println("\n1. Bahasa Melayu");
                                        System.out.println("2. English");
                                        System.out.println("3. Science");
                                        System.out.println("4. History");
                                        System.out.print("Enter subject's mark to be edit: ");
                                        editSubject = input.nextInt();
                                        input.nextLine();
                                        
                                        //Display student's current mark`
                                        System.out.println("\n--Current Mark-- ");
                                            switch (editSubject) {
                                                case 1: System.out.println("Bahasa Melayu: " + stud.getMark(editSubject-1));
                                                        break;
                                                case 2: System.out.println("English: " + stud.getMark(editSubject-1));
                                                        break;
                                                case 3: System.out.println("Science: " + stud.getMark(editSubject-1));
                                                        break;
                                                case 4: System.out.println("History: " + stud.getMark(editSubject-1));
                                                        break;
                                                default: System.out.println("Error: Please only enter 1 - 4 only.");
                                        }
                                    } while (editSubject < 1 || editSubject > 4);

                                    //Store edit type
                                    String subjectText = ("3," + (editSubject-1));
                                    editType.add(subjectText);
                                    
                                    //New mark
                                    System.out.print("Enter new mark: ");
                                    mark = input.nextInt();
                                    input.nextLine();

                                    //If marks over 100 or less than 0
                                            while (mark < 0 || mark > 100) { 
                                                System.out.print("Error: Please enter 0-100 only.");
                                                System.out.print("Enter new mark: ");
                                                mark = input.nextInt();
                                                input.nextLine();               
                                            }
                                    
                                    stud.setMark(editSubject-1, mark);

                                    ArrayList <Integer> marksList = new ArrayList<>();
                                    String[] markSplit = new String[4];
                                    //ArrayList to store student's mark
                                    for (int i = 0; i < 4; i++) {
                                        markSplit[i] = Integer.toString(stud.getMark(i));
                                    }
                                    avgMark = 0;
                                    avgMark = calcAvg(marksList, markSplit);
                                    stud.setavgMark(avgMark);
                                    System.out.println("\nAlert: Student ID [" + stud.getStudentID() + "] - mark edited and average mark updated!\n");
                                    break;
                                }
                        
                        System.out.println("\n1. Undo Edit");
                        System.out.println("2. Continue");
                        System.out.print("Enter [1/2]: ");
                        editNum = input.nextInt();
                        input.nextLine();
                        
                        switch (editNum) {
                            case 1: 
                                    int index = studArr.indexOf(stud);
                                    Student undoStudent = editList.remove((editList.size()-1));
                                    studArr.set(index, undoStudent);

                                    System.out.println("Undo successful!");
                                    system = 'N';
                                    break;
                            case 2: 
                                    System.out.print("Enter 'Y' to continue editing: ");
                                    system = input.next().charAt(0);
                                    input.nextLine();
                                    break;
                        }
                    } while (system == 'y' || system == 'Y');
                    break;
            case 2: //EDIT HISTORY
                    for (int z = 0; z < editList.size(); z++) {

                        String editText[] = editType.get(z).split(",");
                        editNum = Integer.parseInt(editText[0]);
                        editSubject = Integer.parseInt(editText[1]);
                        editStud = editList.get(z);

                        //Search for edited students' latest details
                        for (int x = 0; x < studArr.size(); x++) {
                            if (editStud.getStudentID().equals(studArr.get(x).getStudentID())) {
                                stud = studArr.get(x); //Lock index
                                break;
                            }    
                        }

                        switch (editNum) {   
                            case 1: //Edit Type: Name
                                    System.out.println("+--------+------------+------------+----------------------+----------------------+");
                                    System.out.printf("| %-6s | %-10s | %-10s | %-20s | %-20s |%n", "EditID", "StudentID", "Edit Type", "Old Name", "New Name");
                                    System.out.println("+--------+------------+------------+----------------------+----------------------+");
                                    System.out.printf("| %-6d | %-10s | %-10s | %-20s | %-20s |%n", (z + 1), stud.getStudentID(), "Name", editStud.getName(), stud.getName());
                                    System.out.println("+--------+------------+------------+----------------------+----------------------+");
                                    break;

                            case 2: //Edit Type: Group
                                    System.out.println("+--------+------------+------------+----------------------+----------------------+");
                                    System.out.printf("| %-6s | %-10s | %-10s | %-20s | %-20s |%n", "EditID", "StudentID", "Edit Type", "Old Group", "New Group");
                                    System.out.println("+--------+------------+------------+----------------------+----------------------+");
                                    System.out.printf("| %-6d | %-10s | %-10s | %-20s | %-20s |%n", (z + 1), stud.getStudentID(), "Group", editStud.getGroup(), stud.getGroup());
                                    System.out.println("+--------+------------+------------+----------------------+----------------------+");
                                    break;

                            case 3: //Edit Type: Mark
                                    System.out.println("+--------+------------+------------+------------------+------------+-------------+");
                                    System.out.printf("| %-6s | %-10s | %-10s | %-16s | %-10s | %-10s |%n", "EditID", "StudentID", "Edit Type", "Subject", "Old Mark", "New Mark");
                                    System.out.println("+--------+------------+------------+------------------+------------+-------------+");

                                    switch (editSubject) {
                                        case 0: subject = "Bahasa Melayu"; 
                                                break;
                                        case 1: subject = "English"; 
                                                break;
                                        case 2: subject = "Science"; 
                                                break;
                                        default: subject = "History";
                                    }

                                    System.out.printf("| %-6d | %-10s | %-10s | %-16s | %-10d | %-10d |%n", (z + 1), stud.getStudentID(), "Mark", subject, editStud.getMark(editSubject),stud.getMark(editSubject));
                                    System.out.println("+--------+------------+------------+------------------+------------+-------------+");
                                    break;
                        }
                    }
                    
                    //Restore original data
                    System.out.print("Enter Edit ID to restore previous data [0 to Continue]: ");
                    editNum = input.nextInt();
                    input.nextLine();
                    
                    if (editNum != 0) {
                        for (int j = 0; j < studArr.size(); j++) {
                        found = false;
                            if (editList.get(editNum-1).getStudentID().equals(studArr.get(j).getStudentID())) {
                                found = true;
                                studArr.set(j, editList.remove(editNum-1));
                                break;
                            }
                        }

                        if (found == true) {
                            System.out.println("Edit ID [" + editNum + "] restored!");
                        }
                    } else {
                        break;
                    }
                    break;
        }   
    }
    
    ///Display all students' data [TRAVERSE]
    public static void display(ArrayList <Student> studArr) {

        System.out.printf("--------------------------------------------------------------------------------------------------------------------------------------------------------%n");
            System.out.printf("                                                          Students' Details                                                    %n");
            System.out.printf("--------------------------------------------------------------------------------------------------------------------------------------------------------%n");
            System.out.printf("| %-8s | %-50s | %-8s | %-13s | %-8s | %-8s | %-8s | %-13s | %-6s | %n", "Student ID", "Name", "Group", "Bahasa Melayu", "English", "Science", "History", "Average Mark", "Status");
            System.out.printf("--------------------------------------------------------------------------------------------------------------------------------------------------------%n");

        for (int x = 0; x < studArr.size(); x++) {
            System.out.print(studArr.get(x).toString());
            System.out.printf(" %-6s |  %n", checkStatus(x, studArr));
        }

        System.out.printf("--------------------------------------------------------------------------------------------------------------------------------------------------------%n"); 

    }

    public static void main (String[] args) {
        ArrayList <Student> studArr = new ArrayList<>(); //Primary List
        ArrayList <Student> editList = new ArrayList<>(); //List after edit
        ArrayList <String> editType = new ArrayList<>(); //Type of edit made list
        studentStarter(studArr);
        menuNum = menu();
        
        do {
            switch (menuNum) {
                case 1: addStudent(studArr);
                        break;
                case 2: search(studArr);
                        break;
                case 3: filter(studArr);
                        break;
                case 4: edit(studArr, editList, editType);
                        break;
                case 5: display(studArr);
                        System.out.print("Press 'Enter' To Continue: ");
                        String anyth = input.nextLine();
                        break;
                default: System.out.print("Thank you for using Examination Result Grading System <3");
            } 
            
            System.out.println("");
            menuNum = menu();
        
        } while (menuNum >= 1 && menuNum <= 5);
    }
}