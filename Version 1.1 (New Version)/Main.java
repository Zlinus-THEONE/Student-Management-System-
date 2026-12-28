import Exceptions.DuplicateUsersException;
import Exceptions.InvalidUserException;
import Users.Student;
import Users.Teacher;
import Users.User;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static boolean isOutOfRange(int value, int minimum, int maximum) {
        return value < minimum || value > maximum;
    }
    public static boolean isInvalidInput(Scanner input) {
        if (!input.hasNextInt()) {
            System.out.println("Invalid input! Please enter a valid number!");
            System.out.println("*********************************************");
            System.out.println();
            input.nextLine();
            return true;
        }
        return false;

    }
    public static boolean isInvalidString(String str) {
        return str.isBlank() || str.matches(".*\\d.*");
    }

    public static String stringInput(Scanner input, String display) {
       while (true) {
           System.out.print(display);
           String text = input.nextLine();

           if (isInvalidString(text)) {
               System.out.println("Invalid input! Please enter a valid Name!");
               System.out.println("***********************************************");
               System.out.println();
           } else {
               return text;
           }
       }
    }
    public static int numberedInput(Scanner input, String display, int minimum, int maximum) {
        int value;
        while (true) {
            System.out.print(display);
            if (isInvalidInput(input)) {
                continue;
            }
            value = input.nextInt();
            input.nextLine();

            if (isOutOfRange(value, minimum,maximum)) {
                System.out.println("Invalid Command! Enter numbers from " + minimum +"-"+ maximum);
                System.out.println("*********************************************");
                System.out.println();
            } else {
                break;
            }
        }

        return value;
    }
    public static String checkID(Scanner input, UserService userService, User user) throws InvalidUserException {
        String id;
        while (true) {
            System.out.print("ID: ");
            id = input.nextLine();

            if (id.isBlank()) {
                System.out.println("Invalid input! Please enter a valid ID!");
                System.out.println("*********************************************");
                System.out.println();
                continue;
            }

            if (user != null && user.get_id().equals(id)) {
                break;
            }

            if (userService.findUser(id)) {
                System.out.println("A user already has that ID");
                System.out.println("*********************************************");
                System.out.println();
            } else {
                break;
            }
        }

        return id;
    }
    public static User.Sex checkSex(Scanner input) {
        System.out.println();
        System.out.println("      Sex      ");
        System.out.println("---------------");
        System.out.println("[1] Male");
        System.out.println("[2] Female");
        System.out.println("---------------");
        int option = numberedInput(input, "Select an Option: ", 1, 2);

        return  User.Sex.values()[option - 1];
    }

    public static User.Section checkSection(Scanner input) {
        System.out.println();
        System.out.println("    Section    ");
        System.out.println("---------------");
        for (int i = 0; i < User.Section.values().length; i++) {
            System.out.println("[" + (i + 1) + "] " + User.Section.values()[i]);
        }
        System.out.println("---------------");
        int option = numberedInput(input, "Select an Option: ", 1, User.Section.values().length);

        return User.Section.values()[option - 1];
    }
    public static void checkSubjectGrades(Scanner input, Map<User.Subject, Integer>  subjectGrades) {
        System.out.println();
        System.out.println("   Academic Grades   ");
        System.out.println("---------------------");
        for (User.Subject subject: User.Subject.values()) {
            subjectGrades.put(subject, numberedInput(input,subject+ " Grade: ", 1, 100));
        }
        System.out.println("---------------");
    }

    public static boolean checkLicense(Scanner input) {
        System.out.println();
        System.out.println(" Is the teacher licenced? ");
        System.out.println("--------------------------");
        System.out.println("[1] Yes");
        System.out.println("[2] No");
        System.out.println("--------------------------");
        int option = numberedInput(input, "Select an Option: ", 1, 2);

        return option == 1;
    }
    public static void checkDepartment(Scanner input, Map<User.Section, String> department) {
        System.out.println();
        System.out.println("      DEPARTMENT     ");
        System.out.println("---------------------");
        for (int i = 0; i < User.Subject.values().length; i++) {
            System.out.println("["+(i+1)+"] " + User.Subject.values()[i]);
        }
        System.out.println("["+(User.Subject.values().length+1)+"] None");
        System.out.println("---------------------");
        for (User.Section sec: User.Section.values()) {
            int number = numberedInput(input, sec+": ", 1, User.Subject.values().length+1);

            if (number == User.Subject.values().length+1) {
                department.put(sec, "None");
            } else {
                department.put(sec, User.Subject.values()[number-1].toString());
            }
        }
        System.out.println("---------------------");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        UserService userService = new UserService();

        int command = 0;
        int option = 0;
        int type = 0;

        String firstName = "";
        String lastName = "";
        String middleName = "";
        String id = "";
        int age = 0;
        User.Sex sex;

        boolean systemOn = true;


            while (systemOn) {
                try {

                    System.out.println();
                    System.out.println("---------------------------------");
                    System.out.println("  School User Management System  ");
                    System.out.println("---------------------------------");
                    System.out.println("[1] Register User");
                    System.out.println("[2] Remove User");
                    System.out.println("[3] Find User");
                    System.out.println("[4] View All Users");
                    System.out.println("[5] Update a User");
                    System.out.println("[6] Exit");
                    System.out.println("---------------------------------");
                    command = numberedInput(input, "Enter a command: ", 1, 6);

                    System.out.println();



                    switch (command) {

                        // -------------------------------------- REGISTERING A STUDENT OR TEACHER
                        case 1:
                            System.out.println(" User is a... ");
                            System.out.println("--------------");
                            System.out.println("[1] Student");
                            System.out.println("[2] Teacher");
                            System.out.println("--------------");
                            type = numberedInput(input, "Select an Option: ", 1, 2);
                            System.out.println();

                            firstName = stringInput(input, "First Name: ");
                            lastName = stringInput(input, "Last Name: ");
                            middleName = stringInput(input, "Middle Name: ");
                            id = checkID(input, userService, null);
                            age = numberedInput(input, "Age: ", 1, 100);
                            sex = checkSex(input);


                            if (type == 1) {
                                // --------------- IF STUDENT
                                User.Section section;
                                Map<User.Subject, Integer> subjectGrades = new HashMap<>();

                                section = checkSection(input);
                                checkSubjectGrades(input, subjectGrades);


                                if (userService.registerUser(new Student(firstName, lastName, middleName, id, age, sex, section, subjectGrades))) {
                                    System.out.println("---------------------------------------");
                                    System.out.println("      Registration is a Success!       ");
                                    System.out.println("---------------------------------------");
                                    System.out.println(firstName+" " + middleName.charAt(0)+". " + lastName + " is ADDED to the List!");
                                    System.out.println("---------------------------------------");
                                }
                                else {
                                    System.out.println("---------------------------------------");
                                    System.out.println("          Registration Failed!         ");
                                    System.out.println("---------------------------------------");
                                }
                            }
                            else {
                                // --------------- IF TEACHER
                                boolean isLicenced;
                                Map<User.Section, String> department = new HashMap<>();

                               isLicenced = checkLicense(input);
                               checkDepartment(input, department);

                                if (userService.registerUser(new Teacher(firstName, lastName, middleName, id, age, sex, isLicenced, department))) {
                                    System.out.println("---------------------------------------");
                                    System.out.println("      Registration is a Success!       ");
                                    System.out.println("---------------------------------------");
                                    System.out.println(firstName+" " + middleName.charAt(0)+". " + lastName + " is ADDED to the List!");
                                    System.out.println("---------------------------------------");
                                }
                                else {
                                    System.out.println("---------------------------------------");
                                    System.out.println("          Registration Failed!         ");
                                    System.out.println("---------------------------------------");
                                }
                            }

                            break;



                        // -------------------------------------- REMOVING A USER FROM THE FILES
                        case 2:
                           while (true) {
                               System.out.println();
                               System.out.println("---------------------------------------");
                               System.out.println("  Enter an ID to REMOVE from the list  ");
                               System.out.println("---------------------------------------");
                               System.out.println(" Press / to Exit");
                               System.out.println("---------------------------------------");
                               System.out.println();
                               System.out.print("ID: ");
                               id = input.nextLine();

                               if (id.equals("/")) {
                                   break;
                               } else {
                                   if (userService.removeUser(id)) {
                                       System.out.println("---------------------------------------");
                                       System.out.println("     Successfully removed the user!    ");
                                       System.out.println("---------------------------------------");
                                   }
                               }
                           }
                           break;




                        // -------------------------------------- FINDING A USER FROM THE LIST
                        case 3:
                            while (true) {
                                System.out.println();
                                System.out.println("-----------------------------------------------------");
                                System.out.println("  Enter the user's Name or Id to FIND from the list  ");
                                System.out.println("-----------------------------------------------------");
                                System.out.println(" Press / to Exit");
                                System.out.println("---------------------------------------");
                                System.out.println();
                                System.out.print("Search: ");
                                String search = input.nextLine();

                                if (search.equals("/")) {
                                    break;
                                }
                                if (search.isBlank()) {
                                    System.out.println("Invalid input! Please enter a valid Name!");
                                    System.out.println("***********************************************");
                                    System.out.println();
                                    continue;
                                }

                                List<User> users = userService.searchUser(search);

                                if (users.isEmpty()) {
                                    System.out.println("There was no relevant users found!");
                                } else  {
                                    for (User user: users) {
                                        System.out.println(user);
                                    }
                                }
                            }
                            break;


                        // -------------------------------------- VIEWING TYPES OF USERS
                        case 4:
                            System.out.println(" Which one will you want to view? ");
                            System.out.println("----------------------------------");
                            System.out.println("[1] View All Students");
                            System.out.println("[2] View All Teachers");
                            System.out.println("[3] View All Users");
                            System.out.println("----------------------------------");
                            System.out.println();
                            option = numberedInput(input, "Select an option: ", 1, 3);

                            switch (option) {
                                case 1:
                                    System.out.println("----------------------------------");
                                    System.out.println("           ALL STUDENTS           ");
                                    System.out.println("----------------------------------");
                                    List<Student> students = userService.getAllStudents();
                                    if (students.isEmpty()) {
                                        System.out.println("No Students are Registered");
                                    } else {
                                        for (Student student: students) {
                                            System.out.println(student);
                                        }
                                    }
                                    break;

                                case 2:
                                    System.out.println("----------------------------------");
                                    System.out.println("           ALL TEACHERS           ");
                                    System.out.println("----------------------------------");
                                    List<Teacher> teachers = userService.getAllTeachers();
                                    if (teachers.isEmpty()) {
                                        System.out.println("No Teachers are Registered");
                                    } else  {
                                        for (Teacher teacher: teachers) {
                                            System.out.println(teacher);
                                        }
                                    }
                                    break;

                                case 3:
                                    System.out.println("----------------------------------");
                                    System.out.println("             ALL USERS            ");
                                    System.out.println("----------------------------------");
                                    List<User> users = userService.getAllUsers();

                                    if (users.isEmpty()) {
                                        System.out.println("No Users are Registered");
                                    } else  {
                                        for (User user: users) {
                                            System.out.println(user);
                                        }
                                    }

                                    break;
                            }

                            break;



                        // -------------------------------------- UPDATE A USER'S INFO
                        case 5:
                           while (true) {
                               System.out.println();
                               System.out.println("---------------------------------------");
                               System.out.println("  Enter an ID to EDIT from the list  ");
                               System.out.println("---------------------------------------");
                               System.out.println(" Press / to Exit");
                               System.out.println("---------------------------------------");
                               System.out.println();
                               System.out.print("ID: ");
                               id = input.nextLine();

                               if(id.equals("/")) {
                                   break;
                               } else {
                                   User user = userService.getUser(id);
                                   boolean keepEditing = true;

                                 while (keepEditing) {
                                     System.out.println();
                                     System.out.println("> " + user.get_fullName());
                                     System.out.println("----------------------------------");
                                     System.out.println("[1] Edit Name");
                                     System.out.println("[2] Edit ID");
                                     System.out.println("[3] Edit Age");
                                     System.out.println("[4] Edit Sex");
                                     if (user instanceof Student) {
                                         System.out.println("[5] Edit Section");
                                         System.out.println("[6] Edit Grades");
                                     }
                                     else if (user instanceof Teacher) {
                                         System.out.println("[5] Edit License");
                                         System.out.println("[6] Edit Department");
                                     }
                                     System.out.println("[7] Exit");
                                     System.out.println("----------------------------------");


                                     option = numberedInput(input, "Select an Option: ", 1, 7);

                                     switch (option) {
                                         case 1:
                                             firstName = stringInput(input, "First Name: ");
                                             lastName = stringInput(input, "Last Name: ");
                                             middleName = stringInput(input, "Middle Name: ");

                                             user.set_firstName(firstName);
                                             user.set_lastName(lastName);
                                             user.set_middleName(middleName);
                                             user.set_fullName(firstName, lastName, middleName);
                                             break;
                                         case 2:
                                             String oldId = user.get_id();
                                             id = checkID(input, userService, user);
                                             if (userService.changeUserID(oldId, id)) {
                                                 System.out.println("[ "+ oldId + " -> " + id + "]");
                                             } else  {
                                                 System.out.println("Unable to change the user's ID  ");
                                                 System.out.println("**************************************");
                                             }

                                             break;
                                         case 3:
                                             user.set_age(numberedInput(input, "Age: ", 1, 100));
                                             break;
                                         case 4:
                                             user.set_sex(checkSex(input));
                                             break;
                                         case 5:
                                             if (user instanceof Student) {
                                                 ((Student) user).set_section(checkSection(input));
                                             } else if (user instanceof Teacher) {
                                                 ((Teacher) user).setLicence(checkLicense(input));
                                             }
                                             break;
                                         case 6:
                                             if (user instanceof Student) {
                                                 Map<User.Subject, Integer> subjectGrades = new HashMap<>();
                                                 checkSubjectGrades(input, subjectGrades);

                                                 ((Student) user).set_subjectGrades(subjectGrades);

                                             } else if (user instanceof Teacher) {
                                                 Map<User.Section, String> department = new HashMap<>();
                                                 checkDepartment(input, department);

                                                 ((Teacher) user).set_department(department);
                                             }
                                             break;
                                         case 7:
                                             keepEditing = false;
                                             break;


                                     }
                                 }
                               }
                           }
                           break;

                        case 6:
                            systemOn = false;
                            System.out.println();
                            System.out.println("---------------------------------");
                            System.out.println(" THANK YOU FOR USING OUR SYSTEM! ");
                            System.out.println("---------------------------------");
                            break;


                    }
                } catch (InvalidUserException | DuplicateUsersException e) {
                    System.out.println(e.getMessage());
                    System.out.println("**************************************");
                    System.out.println();
                }
            }


    }
}
