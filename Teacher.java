package Users;

import java.util.HashMap;
import java.util.Map;
import java.lang.String;

public class Teacher extends User {
    private boolean _IsLicenced;
    private final Map<Section, String> _department = new HashMap<>();

    public Teacher(String firstName, String lastName, String middleName, String id, int age, Sex sex, boolean isLicenced, Map<Section, String> department) {
        super(firstName, lastName, middleName, id, age, sex);

        setLicence(isLicenced);
        set_department(department);
    }

    public void setLicence(boolean licence) {
        _IsLicenced = licence;
    }
    public void set_department(Map<Section, String> department) {
        _department.clear();
        _department.putAll(department);
    }

    public boolean isLicenced() {
        return _IsLicenced;
    }
    public Map<Section, String> get_department() {
        return _department;
    }

    public java.lang.String toString() {
         StringBuilder sb = new StringBuilder();

         sb.append(super.toString());
         sb.append(" - Is Licensed: ").append(isLicenced()).append("\n");
         sb.append("----------------------------------\n");
         sb.append("Department:\n");

         for (Map.Entry<Section, String> entry: _department.entrySet()) {
             sb.append("- ").append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
         }

         return sb.toString();
    }

}
