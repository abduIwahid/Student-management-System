import java.util.*;
public class pfproject {
    static Scanner input = new Scanner(System.in);

    static ArrayList<Integer> ids = new ArrayList<>();
    static ArrayList<String> names = new ArrayList<>();
    static ArrayList<Integer> ages = new ArrayList<>();
    static ArrayList<String> programs = new ArrayList<>();
    static ArrayList<Integer> semesters = new ArrayList<>();
    static ArrayList<int[]> marksList = new ArrayList<>();

    public static void main(String[] args) {
        int choice = 0;

        while (choice != 5) {
            System.out.println("\n STUDENT MANAGEMENT SYSTEM ");
            System.out.println("\n1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Delete Student by ID");
            System.out.println("5. Exit");
            System.out.print("Enter your choice (1-5): ");

            try {
                choice = input.nextInt();
                input.nextLine();

                switch (choice) {
                    case 1: addStudent();
                        break;
                    case 2: viewStudents();
                        break;
                    case 3: searchStudent();
                        break;
                    case 4: deleteStudent();
                        break;
                    case 5: System.out.println("Goodbye!");
                        break;
                    default: System.out.println("Invalid option! Please try again.");
                        break;
                }

            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number.");
                input.nextLine();
            }
        }
    }

    public static void addStudent() {
        try {
            System.out.print("Enter ID : ");
            int id = input.nextInt();

            System.out.print("Enter Full Name : ");
            String name = input.next();
            input.nextLine();

            System.out.print("Enter Age : ");
            int age = input.nextInt();

            System.out.print("Enter Program : ");
            String program = input.next();

            System.out.print("Enter Semester : ");
            int sem = input.nextInt();

            int[] marks = new int[3];
            System.out.println("Enter Marks for 3 subjects :");
            for (int i = 0 ; i < 3 ; i++) {
                System.out.print("Subject " + (i + 1) + ": ");
                marks[i] = input.nextInt();
            }

            ids.add(id);
            names.add(name);
            ages.add(age);
            programs.add(program);
            semesters.add(sem);
            marksList.add(marks);

            System.out.println("Student added successfully.");
            
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter correct values.");
            input.nextLine();
        }
    }

    public static void viewStudents() {
        if (ids.size() == 0) {
            System.out.println("No students found.");
            return;
        }

        for (int i = 0; i < ids.size(); i++) {
            displayStudent(i);
        }
    }

    public static void searchStudent() {
        try {
            System.out.print("Enter ID to search: ");
            int searchId = input.nextInt();
            int index = -1;

            for (int i = 0; i < ids.size(); i++) {
                if (ids.get(i) == searchId) {
                    index = i;
                    break;
                }
            }

            if (index != -1) {
                displayStudent(index);
            } else {
                System.out.println("Student with ID " + searchId + " not found.");
            }

        } catch (InputMismatchException e) {
            System.out.println("Invalid input.");
            input.nextLine();
        }
    }

    public static void deleteStudent() {
        try {
            System.out.print("Enter ID to delete: ");
            int deleteId = input.nextInt();
            int index = -1;

            for (int i = 0; i < ids.size(); i++) {
                if (ids.get(i) == deleteId) {
                    index = i;
                    break;
                }
            }

            if (index != -1) {
                ids.remove(index);
                names.remove(index);
                ages.remove(index);
                programs.remove(index);
                semesters.remove(index);
                marksList.remove(index);

                System.out.println("Student deleted successfully.");
            } else {
                System.out.println("Student with ID " + deleteId + " not found.");
            }

        } catch (InputMismatchException e) {
            System.out.println("Invalid input.");
            input.nextLine();
        }
    }

    public static void displayStudent(int index) {
        System.out.println("\n--- Student Details ---");
        System.out.println("ID       : " + ids.get(index));
        System.out.println("Name     : " + names.get(index));
        System.out.println("Age      : " + ages.get(index));
        System.out.println("Program  : " + programs.get(index));
        System.out.println("Semester : " + semesters.get(index));
        System.out.println("Marks:");
        int[] marks = marksList.get(index);
        for (int i = 0; i < marks.length; i++) {
            System.out.println("  Subject " + (i + 1) + " : " + marks[i]);
        }
        System.out.println("-------------------------");
    }
}













