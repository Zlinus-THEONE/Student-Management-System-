package Repositories;

import Users.Student;
import Users.Teacher;
import Users.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserRepository implements Repository<String, User> {
    private final Map<String, User> _users = new HashMap<>();

    @Override
    public boolean add(User user) {
        return _users.putIfAbsent(user.get_id(), user) == null;
    }
    public boolean remove(String id) {
        return _users.remove(id) != null;
    }
    public boolean find(String id) {
        return _users.containsKey(id);
    }
    public User getById(String id) {
        return _users.get(id);
    }
    public List<User> getAll() {return new ArrayList<>(_users.values());}


    public List<User> search(String keyword) {
        List<User> users = new ArrayList<>();
        String[] words = keyword.toLowerCase().trim().split("\\s+");

        boolean allWordsMatched = false;

        for (User user: _users.values()) {
            for (String word: words) {
                if (user.get_firstName().toLowerCase().contains(word)
                        || user.get_lastName().toLowerCase().contains(word)
                        || user.get_middleName().toLowerCase().contains(word)
                        || user.get_id().toLowerCase().contains(word)) {
                    allWordsMatched = true;
                    break;
                }
            }

            if (allWordsMatched) {
                users.add(user);
                allWordsMatched = false;
            }
        }

       return users;
    }

    public boolean changeID(String oldId, String newId) {
        if (find(oldId) && !find(newId)) {
            User user = _users.get(oldId);
            
            _users.remove(oldId);

            user.set_id(newId);
            _users.put(newId, user);

            return true;
        }

        return false;
    }


    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();

        for (User user: _users.values()) {
            if (user instanceof Student) {
                students.add((Student) user);
            }
        }

        return students;
    }

    public List<Teacher> getAllTeachers() {
        List<Teacher> teachers = new ArrayList<>();

        for (User user: _users.values()) {
            if (user instanceof Teacher) {
                teachers.add((Teacher) user);
            }
        }

        return teachers;
    }

}
