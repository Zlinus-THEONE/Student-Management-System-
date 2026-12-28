package Users;

import java.util.HashMap;
import java.util.Map;

public class Student extends User{
    private Section _section;
    private final Map<Subject, Integer> _subjectGrades = new HashMap<>();

    private int generalAverage;

    public Student(String firstName, String lastName, String middleName, String id, int age, Sex sex, Section section, Map<Subject, Integer> subjectGrades) {
        super(firstName, lastName, middleName, id, age, sex);

        set_section(section);
        set_subjectGrades(subjectGrades);
    }

    public void calculateGrades(Map<Subject, Integer> subjectGrades) {
        int total = 0;

        for (Subject subject: Subject.values()) {
           total += subjectGrades.get(subject);
        }

        generalAverage = total/Subject.values().length;
    }


    public void set_section(Section section) {
        _section = section;
    }
    public void set_subjectGrades(Map<Subject, Integer> subjectGrades) {
        for (Subject subject: Subject.values()) {
            _subjectGrades.put(subject, subjectGrades.get(subject));
        }
        calculateGrades(subjectGrades);
    }

    public Section get_section() {
        return _section;
    }
    public Map<Subject, Integer> get_subjectGrades(){
        return _subjectGrades;
    }


    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append(super.toString());
        sb.append(" - Section: ").append(get_section()).append("\n");
        sb.append("----------------------------------\n");
        sb.append("Subject Grades:\n");

        for (Map.Entry<Subject, Integer> entry: _subjectGrades.entrySet()) {
            sb.append("- ").append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }
        sb.append("----------------------------------\n");
        sb.append("GENERAL AVERAGE: ").append(generalAverage);

        return sb.toString();
    }

}
