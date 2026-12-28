package Users;

public abstract class User {
    private java.lang.String _fullName;
    private java.lang.String _firstName;
    private java.lang.String _lastName;
    private java.lang.String _middleName;

    private java.lang.String _id;

    private int _age;
    private Sex _sex;

    public User(java.lang.String firstName, java.lang.String lastName, java.lang.String middleName, java.lang.String id, int age, Sex sex) {
        set_firstName(firstName);
        set_lastName(lastName);
        set_middleName(middleName);
        set_id(id);
        set_age(age);
        set_sex(sex);

        set_fullName(firstName, lastName, middleName);
    }


    // ---------- SETTERS
    public void set_fullName(java.lang.String firstName, java.lang.String lastName, java.lang.String middleName) {
        _fullName = firstName+" " + middleName.charAt(0)+". " + lastName;
    }
    public void set_firstName(java.lang.String firstName) {
        _firstName = firstName;
    }
    public void set_lastName(java.lang.String lastName) {
        _lastName = lastName;
    }
    public void set_middleName(java.lang.String middleName) {
        _middleName = middleName;
    }
    public void set_id(java.lang.String id) {
        _id = id;
    }
    public void set_age(int age) {
        _age = age;
    }
    public void set_sex(Sex sex) {
        _sex = sex;
    }

    // ---------- GETTERS
    public java.lang.String get_fullName() {
        return _fullName;
    }
    public java.lang.String get_firstName() {
        return _firstName;
    }
    public java.lang.String get_lastName() {
        return _lastName;
    }
    public java.lang.String get_middleName() {
        return _middleName;
    }
    public java.lang.String get_id() {
        return _id;
    }
    public int get_age() {
        return _age;
    }
    public Sex get_sex() {
        return  _sex;
    }

    public enum Sex {
        Male,
        Female
    }

    public enum Subject {
        English,
        Math,
        Science,
        Humanities
    }

    public enum Section {
        Gates,
        Jobs,
        Plato,
        Aristotle,
        Marx,
    }

    public java.lang.String toString() {
        return "\n " + get_fullName() + "\n"
                + "---------------------------------- \n"
                + " |  ID: " + get_id() + " |\n"
                + "---------------------------------- \n"
                + " - Age: " + get_age() + "\n"
                + " - Sex: " + get_sex() + "\n";
    }

}
