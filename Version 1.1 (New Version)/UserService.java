import Exceptions.DuplicateUsersException;
import Exceptions.InvalidUserException;
import Repositories.UserRepository;
import Users.Student;
import Users.Teacher;
import Users.User;

import java.util.ArrayList;
import java.util.List;

public class UserService {
    private  final UserRepository _userRepository = new UserRepository();

    private boolean isValidUser(User user) {
        return user != null
                && user.get_id() != null
                && !user.get_id().isBlank()
                && user.get_fullName() != null
                && !user.get_fullName().isBlank();
    }
    private boolean checkUserExists(User user) {
        return _userRepository.find(user.get_id());
    }

    private void checkId(String id) throws InvalidUserException {
        if (id == null || id.isBlank()) {
            throw new InvalidUserException("Invalid ID! Try typing another one!");
        }
    }
    private void checkUser(User user) throws InvalidUserException {
        if (user == null) {
            throw new InvalidUserException("User not found!");
        }
    }

    // REGISTERING PROCESS FOR ADDING USERS
    public boolean registerUser(User user) throws InvalidUserException, DuplicateUsersException {
        if (!isValidUser(user)) {
            throw new InvalidUserException("Invalid User! Please enter a valid ID and Name!  \n ******************************** \n\n");
        }
        else if (checkUserExists(user)) {
            throw new DuplicateUsersException("A user already has that ID!  \n ******************************** \n\n");
        }

        return _userRepository.add(user);
    }

    // REMOVING PROCESS
    public boolean removeUser(String id) throws InvalidUserException {
        checkId(id);
        User user = _userRepository.getById(id);
        checkUser(user);

        return _userRepository.remove(id);
    }

    public boolean findUser(String id) throws InvalidUserException {
        checkId(id);
        return _userRepository.find(id);
    }


    // SEARCHING A CERTAIN USER FROM NAME
    public List<User> searchUser(String keyword) throws InvalidUserException{
        if (keyword == null || keyword.isBlank()) {
            throw new InvalidUserException("Input is blank. Please type an valid ID or Name!");
        }

        return new ArrayList<>(_userRepository.search(keyword));
    }


    // REPLACING USER ID
    public boolean changeUserID(String oldId, String newId) throws InvalidUserException {
        if (oldId.equals(newId)) {
            return true;
        }

        checkId(newId);
        return _userRepository.changeID(oldId, newId);
    }


    // OBTAINING A CERTAIN USER
    public User getUser(String id) throws InvalidUserException {
        checkId(id);
        User user = _userRepository.getById(id);
        checkUser(user);

        return user;
    }

    public List<User> getAllUsers() {
        return _userRepository.getAll();
    }

    public List<Student> getAllStudents() {
        return _userRepository.getAllStudents();
    }

    public List<Teacher> getAllTeachers() {
        return _userRepository.getAllTeachers();
    }
}
