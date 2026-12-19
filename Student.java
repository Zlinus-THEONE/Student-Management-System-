import java.util.HashMap;
import java.util.Locale;

public class Student {
    private String _fullName;
    private String _firstName;
    private String _lastName;
    private String _middleName;

    private String _studentID;
    private int _age;
    private Sex _sex;
    private Section _section;

    private HashMap<Subject, Integer> _subjectGrades = new HashMap<>();
    private double _generalAverage;

    public Student(String firstName, String lastName, String middleName,  String studentID, int age, Sex sex, Section section, HashMap<Subject, Integer> subjectGrades) {
        setFirstName(firstName);
        setLastName(lastName);
        setMiddleName(middleName);
        setFullName(firstName, lastName, middleName);

        setAge(age);
        setSex(sex);
        setSection(section);
        setStudentID(studentID);

        setAllGrades(subjectGrades);
    }

    //----- GRADE SETTERS AND GETTERS ----
    private void calculateGrades() {
        int total = 0;

        for (int grade: _subjectGrades.values()) {
            total += grade;
        }

        _generalAverage = (double) total/_subjectGrades.size();
    }
    public void setAllGrades(HashMap<Subject, Integer> subjectGrades) {
        for (int i = 0; i < Student.Subject.values().length; i++) {
            _subjectGrades.put(Subject.values()[i], subjectGrades.get(Subject.values()[i]));
        }
        calculateGrades();
    }
    public void setGrade(Subject subject, int grade) {
        _subjectGrades.put(subject, grade);
        calculateGrades();
    }
    public HashMap<Subject, Integer> getAllGrades() {
        return _subjectGrades;
    }
    public int getGrade(Subject subject) {
        return _subjectGrades.get(subject);
    }


    //----- SETTERS ----
    public void setFullName(String firstName, String lastName, String middleName) {
        _fullName = firstName +" "+ middleName.charAt(0) +". "+ lastName;
    }
    public void setFirstName(String firstName) {
        _firstName = firstName;
    }
    public void setLastName(String lastName) {
        _lastName = lastName;
    }
    public void setMiddleName(String middleName) {
        _middleName = middleName;
    }
    public void setStudentID(String studentID) {
        _studentID = studentID;
    }

    public void setAge(int age) {
        _age = age;
    }

    public void setSex(Sex sex) {
        _sex = sex;
    }
    public void setSection(Section section) {
        _section = section;
    }

    //---- GETTERS ----
    public String getFullName() {return _fullName;}
    public String getFirstName() {
        return _firstName;
    }
    public String getLastName() {
        return _lastName;
    }
    public String getMiddleName() {
       return _middleName;
    }
    public String getStudentID() {
        return _studentID;
    }

    public int getAge() {
        return _age;
    }

    public Sex getSex() {
        return _sex;
    }
    public Section getSection() {
        return _section;
    }

    public double getGeneralAverage() {return _generalAverage;}

    //---- ENUMS ----
    public enum Sex{
        Male,
        Female
    }

    public enum Section{
        Gates,
        Jobs,
        Socrates,
        Plato,
        Locke
    }

    public enum Subject{
        Science,
        English,
        Math
    }


    public String toString() {
        return getFullName() + "\n"
                + "STUDENT ID: " + getStudentID() + "\n"
                + "- Section: " + getSection() + "\n"
                + "- Age: " + getAge() + "\n"
                + "- Sex: " + getSex();
    }
}
