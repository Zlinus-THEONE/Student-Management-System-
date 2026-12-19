import java.util.ArrayList;
import java.util.HashMap;

public class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();

    // -------- ADDING A STUDENT
    public void addStudent(String firstName, String lastName, String middleName, String studentID, int age, Student.Sex sex, Student.Section section,   HashMap<Student.Subject, Integer> subjectGrades) {
        students.add(new Student(firstName, lastName, middleName, studentID, age, sex, section, subjectGrades));
    }

    // -------- REMOVING A STUDENT
    public void removeStudent(String studentID) {
        Student theStudent = getStudentByID(studentID);

        if (theStudent == null) {
            System.out.println("       Student not found! Try another ID!        ");
            System.out.println("*************************************************");
        } else {
            System.out.println("==================================================");
            System.out.println("Successfully REMOVED " + theStudent.getFullName() );
            students.remove(theStudent);
        }
    }

    // -------- GET A STUDENT BY ID
    public Student getStudentByID(String studentID) {
        for (Student student: students) {
            if (student.getStudentID().equals(studentID)) {
                return student;
            }
        }
        return null;
    }

    // -------- FINDING A STUDENT
    private static void displayFoundStudent(Student student) {
        System.out.println("========================================");
        System.out.println("          STUDENT INFORMATION           ");
        System.out.println("========================================");
        System.out.println(" || LAST NAME:" + student.getLastName());
        System.out.println(" || FIRST NAME: " + student.getFirstName());
        System.out.println(" || MIDDLE NAME: " + student.getMiddleName());
        System.out.println("========================================");
        System.out.println("  > SECTION:" + student.getSection());
        System.out.println("  > STUDENT ID:" + student.getStudentID());
        System.out.println("  > SEX: " + student.getSex());
        System.out.println("  > AGE: " + student.getAge());
        System.out.println("========================================");
        System.out.println("            ACADEMIC GRADES             ");
        System.out.println("========================================");
        for (int j = 0; j < Student.Subject.values().length; j++) {
            System.out.println(Student.Subject.values()[j] + ": " + student.getGrade(Student.Subject.values()[j]));
        }
        System.out.println("========================================");
        System.out.println("GENERAL AVERAGE: " + student.getGeneralAverage());
        System.out.println();
    }
    public void findStudent(String search) {
        for (Student student: students) {
            if (student.getFullName().replace(" ", "").toLowerCase().equals(search)
                    || student.getFirstName().replace(" ", "").toLowerCase().equals(search)
                    || student.getLastName().replace(" ", "").toLowerCase().equals(search)
                    || student.getMiddleName().replace(" ", "").toLowerCase().equals(search)
                    || student.getFullName().replace(" ", "").toLowerCase().contains(search))
            {
                displayFoundStudent(student);
            }
            else if (student.getStudentID().toLowerCase().equals(search) || student.getStudentID().toLowerCase().contains(search)) {
                displayFoundStudent(student);
            }
            else {
                System.out.println("Student not found! Try another Student ID or NAME!");
                System.out.println("*************************************************");
            }
        }
    }


    //  -------- PRINTS ALL THE LEARNERS' INFORMATION
    public void displayStudents() {
        int number = 0;

        if (students.isEmpty()) {
            System.out.println("There is NO REGISTERED students in the list. Register one!");
        } else {
            for (Student student : students) {
                number++;
                System.out.println("|" + number + "| " + student);
                System.out.println("| ACADEMIC GRADES |");
                for (int j = 0; j < Student.Subject.values().length; j++) {
                    System.out.println(Student.Subject.values()[j] + ": " + student.getGrade(Student.Subject.values()[j]));
                }
                System.out.println("==============");
                System.out.println("GENERAL AVERAGE: " + student.getGeneralAverage());
                System.out.println();
            }
        }
    }

    public int getMasterListSize() {
        return students.size();
    }


}
