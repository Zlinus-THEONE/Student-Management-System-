import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static boolean isOutOfRange(int number, int minimum, int maximum) {
        return number < minimum || number > maximum;
    }
    public static boolean isValidString(String str) {
        return str.trim().isEmpty() || str.matches(".*\\d.*");
    }
    public static boolean isValidInteger(Scanner input) {
        if (!input.hasNextInt()) {
            System.out.println("Invalid input! Please enter a valid number!");
            System.out.println("*********************************************");
            System.out.println();
            input.nextLine();
            return true;
        }
        return false;
    }

    public static String chosenName(Scanner input, String display, String name) {
        while (true) {
            System.out.print(display);
            name = input.nextLine();
            if (isValidString(name)) {
                System.out.println("Invalid name! No numbers allowed!");
                System.out.println("*********************************");
                System.out.println();
            } else {
                break;
            }
        }
        return name;
    }
    public static String chosenStudentID(Scanner input, StudentManager studentManager ,Student theStudent, String studentID) {
       while (true) {
           System.out.print("Student ID: ");
           studentID = input.nextLine();

           if (theStudent != null && theStudent.getStudentID().equals(studentID)) {
               break;
           }
           if (studentManager.getStudentByID(studentID) != null) {
               System.out.println("Student ID Unavailable! A student already has that ID!");
               System.out.println("******************************************************");
               System.out.println();
           } else {
               break;
           }
       }
        return studentID;
    }
    public static int chosenAge(Scanner input, int age) {
        while (true) {
            System.out.print("Age: ");
            if (isValidInteger(input)) {
                continue;
            }
            age = input.nextInt();
            input.nextLine();

            if (isOutOfRange(age, 1, 100)){
                System.out.println("Invalid input! Please enter a number from 1-100");
                System.out.println("*************************************************");
                System.out.println();
            } else {
                break;
            }
        }

        return age;
    }
    public static Student.Sex chosenSex(Scanner input, Student.Sex sex) {
        int sexChoice;

        while (true) {
            System.out.println();
            System.out.println("--- SEX -- >");
            System.out.println("[1] Male");
            System.out.println("[2] Female");
            System.out.println("-----------");
            System.out.print("Choose: ");
            if (isValidInteger(input)) {
                continue;
            }
            sexChoice = input.nextInt();
            input.nextLine();

            if (isOutOfRange(sexChoice, 1, 2)) {
                System.out.println("Invalid command! Please enter a number from 1-2");
                System.out.println("***********************************************");
                System.out.println();
            } else {
                break;
            }
        }

        return Student.Sex.values()[sexChoice-1];
    }
    public static Student.Section chosenSection(Scanner input, Student.Section section) {
        int sectionChoice;
        while (true) {
            System.out.println("--- SECTION -- >");
            for (int i = 0; i < Student.Section.values().length; i++) {
                System.out.println("["+(i+1)+"] " + Student.Section.values()[i]);
            }
            System.out.println("----------------");
            System.out.print("Choose: ");
            if(isValidInteger(input)) {
                continue;
            }
            sectionChoice = input.nextInt();
            input.nextLine();

            if (isOutOfRange(sectionChoice, 1, Student.Section.values().length)) {
                System.out.println("Invalid input! Please enter a number from 1-100");
                System.out.println("*************************************************");
                System.out.println();
            } else {
                break;
            }
        }

        return Student.Section.values()[sectionChoice-1];
    }
    public static int chosenSubjectGrade(Scanner input, int index) {
        int grade;

        while (true) {
            System.out.print(Student.Subject.values()[index] + " Grade: ");
            if (isValidInteger(input)) {
                continue;
            }
            grade = input.nextInt();
            input.nextLine();

            if (isOutOfRange(grade, 0, 100)) {
                System.out.println("Invalid command! Please enter a number from 0-100");
                System.out.println("***********************************************");
                System.out.println();
            } else {
                break;
            }
        }

      return grade;
    }

   void main(String[] args) {
        Scanner input = new Scanner(System.in);
        StudentManager studentManager = new StudentManager();
        ServiceController controller = new ServiceController(studentManager);

        boolean systemOn = true;

        String firstName = "";
        String lastName = "";
        String middleName = "";

        String studentID = "";
        int age = 1;
        Student.Sex sex = Student.Sex.Male;
        Student.Section section = Student.Section.Gates;

        HashMap<Student.Subject, Integer> subjectGrades = new HashMap<>();


        while (systemOn) {
            System.out.println();
            System.out.println("========================================");
            System.out.println("       STUDENT MANAGEMENT SYSTEM        ");
            System.out.println("========================================");
            System.out.println("[1] Register Student");
            System.out.println("[2] Remove Student");
            System.out.println("[3] Find Student");
            System.out.println("[4] Display All Students");
            System.out.println("[5] Update Student Info");
            System.out.println("[6] Exit");
            System.out.println("========================================");
            System.out.println();

            System.out.print("Select a Command: ");
            if (isValidInteger(input)) {
                continue;
            }
            int command =  input.nextInt();
            input.nextLine();

            // CHECKS THE COMMAND IF VALID
            if (isOutOfRange(command, 1, 6)) {
                System.out.println("Invalid command! Please enter a number from 1-6");
                System.out.println("***********************************************");
                continue;
            }
            if (command > 1 &&  studentManager.getMasterListSize() <= 0 && command != 6) {
                System.out.println("Command Unavailable! Try Registering a New Student!");
                System.out.println("***************************************************");
                continue;
            }

            // COMMITS THE COMMAND
            switch (command) {
                case 1:
                    System.out.println("========================================");
                    System.out.println("          STUDENT INFORMATION           ");
                    System.out.println("========================================");
                    firstName = chosenName(input, "First Name: ", firstName);
                    lastName = chosenName(input, "Last Name: ", lastName);
                    middleName = chosenName(input, "Middle Name: ", middleName);
                    studentID = chosenStudentID(input, studentManager, null, studentID);
                    age = chosenAge(input, age);
                    sex = chosenSex(input, sex);
                    section = chosenSection(input, section);

                    System.out.println();

                    System.out.println("========================================");
                    System.out.println("            ACADEMIC GRADES             ");
                    System.out.println("========================================");
                    for (int i = 0; i < Student.Subject.values().length; i++) {
                        subjectGrades.put(Student.Subject.values()[i], chosenSubjectGrade(input, i));
                    }

                    studentManager.addStudent(firstName, lastName, middleName, studentID, age, sex, section, subjectGrades);
                    System.out.println("========================================");
                    System.out.println("Successfully ADDED " + firstName+" " + middleName.charAt(0)+". " + lastName);
                    break;

                case 2:
                    System.out.println("==================================================");
                    System.out.println("Enter the student's ID to remove (Enter / to Exit)");
                    System.out.println("==================================================");
                    while (true) {
                        System.out.println();
                        System.out.print("Student ID: ");
                        studentID = input.nextLine().toLowerCase().replace(" ", "");

                        if (studentID.equals("/")) {
                            break;
                        } else {
                            studentManager.removeStudent(studentID);
                        }
                    }
                    break;

                case 3:
                    System.out.println("========================================================");
                    System.out.println("Enter the student's ID or NAME to find (Enter / to Exit)");
                    System.out.println("========================================================");
                    while (true) {
                        System.out.println();
                        System.out.print("Search Student: ");
                        String search = input.nextLine().toLowerCase().replace(" ", "");

                        if (search.equals("/")) {
                            break;
                        } else {
                            studentManager.findStudent(search);
                        }
                    }
                    break;

                case 4:
                    studentManager.displayStudents();
                    break;

                case 5:
                    System.out.println("========================================================");
                    System.out.println("    Enter the student's ID to edit (Enter / to Exit)    ");
                    System.out.println("========================================================");
                    Student theStudent;
                    boolean stillEditing = false;

                    while (true) {
                        System.out.println();
                        System.out.print("Student ID: ");
                        studentID = input.nextLine().toLowerCase().replace(" ", "");

                        if (studentID.equals("/")) {
                            break;
                        }
                        else {
                            theStudent = studentManager.getStudentByID(studentID);

                            if (theStudent == null) {
                                System.out.println("       Student not found! Try another ID!        ");
                                System.out.println("*************************************************");

                            }
                            else {
                                stillEditing = true;
                            }
                        }

                        while (stillEditing) {
                            System.out.println();
                            System.out.println("========================================");
                            System.out.println("STUDENT: " + theStudent.getFullName());
                            System.out.println("========================================");
                            System.out.println("[1] Name");
                            System.out.println("[2] Student ID");
                            System.out.println("[3] Age");
                            System.out.println("[4] Sex");
                            System.out.println("[5] Section");
                            System.out.println("[6] Grades");
                            System.out.println("[7] Exit");
                            System.out.println("========================================");
                            System.out.print("Choose an option: ");
                            if(isValidInteger(input)) {
                                continue;
                            }
                            int editChoice = input.nextInt();
                            input.nextLine();

                            System.out.println("========================================");
                            switch (editChoice) {
                                case 1:
                                    theStudent.setFirstName(chosenName(input, "First Name: ", firstName));
                                    theStudent.setLastName(chosenName(input, "Last Name: ", lastName));
                                    theStudent.setMiddleName(chosenName(input, "Middle Name: ", middleName));
                                    theStudent.setFullName(theStudent.getFirstName(), theStudent.getLastName(), theStudent.getMiddleName());
                                    break;
                                case 2:
                                    theStudent.setStudentID(chosenStudentID(input, studentManager, theStudent, studentID));
                                    break;
                                case 3:
                                    theStudent.setAge(chosenAge(input, age));
                                    break;
                                case 4:
                                    theStudent.setSex(chosenSex(input, sex));
                                    break;
                                case 5:
                                    theStudent.setSection(chosenSection(input, section));
                                    break;
                                case 6:
                                    System.out.println();
                                    System.out.println("========================================");
                                    System.out.println("                SUBJECTS                ");
                                    System.out.println("========================================");
                                    for (int i = 0; i < Student.Subject.values().length; i++) {
                                        System.out.println("["+(i+1)+"] " + Student.Subject.values()[i]);
                                    }
                                    System.out.println("["+(Student.Subject.values().length+1)+"] Change All Grades");

                                    System.out.println("========================================");
                                    System.out.print("Choose a Subject: ");
                                    if(isValidInteger(input)) {
                                        continue;
                                    }

                                    System.out.println("========================================");
                                    int editGrade = input.nextInt();
                                    input.nextLine();

                                    if (editGrade == Student.Subject.values().length+1) {
                                        for (int i = 0; i < Student.Subject.values().length; i++) {
                                            theStudent.setGrade(Student.Subject.values()[i], chosenSubjectGrade(input, i));
                                        }
                                    }
                                    else if (editGrade >= 1 && editGrade <= Student.Subject.values().length)  {
                                        theStudent.setGrade(Student.Subject.values()[editGrade-1],chosenSubjectGrade(input, editGrade-1));
                                    }
                                    else {
                                        System.out.println("Invalid subject selection!");
                                    }

                                    break;
                                case 7:
                                    stillEditing = false;
                                    break;
                            }
                        }
                    }
                    break;

                case 6:
                    systemOn = false;
                    System.out.println("========================================");
                    System.out.println("     Thank you for using the System!    ");
                    System.out.println("========================================");

            }

        }
    }
}
