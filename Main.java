
import java.util.Scanner;

public class Main {

    static AdvisingSystem system = new AdvisingSystem();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        // Load data from CSV files — update the paths to match your files!
        system.loadStudentsFromCSV("students_100.csv");
        system.loadEventsFromCSV("events_40.csv");

        int choice;
        do {
            printMenu();
            choice = Integer.parseInt(scanner.nextLine().trim());
            handleChoice(choice);
        } while (choice != 0);

        System.out.println("Goodbye!");
        scanner.close();
    }

    static void printMenu() {
        System.out.println("\n===== Student Advising System =====");
        System.out.println("--- Students ---");
        System.out.println("1.  Add a student");
        System.out.println("2.  Search student by ID");
        System.out.println("3.  Search student by email");
        System.out.println("4.  Print students by major");
        System.out.println("5.  Print students by year level");
        System.out.println("6.  Print students by name");
        System.out.println("7.  Print students by partial name");
        System.out.println("8.  Print all students");
        System.out.println("9.  Delete a student");
        System.out.println("--- Events ---");
        System.out.println("10. Schedule a meeting");
        System.out.println("11. Schedule a workshop");
        System.out.println("12. Print events by title");
        System.out.println("13. Print events by student name");
        System.out.println("14. Print workshop students");
        System.out.println("15. Print all events alphabetically");
        System.out.println("0.  Exit");
        System.out.print("Enter your choice: ");
    }

    static void handleChoice(int choice) {
        switch (choice) {
            case 1:  addStudent();            break;
            case 2:  searchById();            break;
            case 3:  searchByEmail();         break;
            case 4:  printByMajor();          break;
            case 5:  printByYearLevel();      break;
            case 6:  printByName();           break;
            case 7:  printByPartialName();    break;
            case 8:  system.printAllStudents(); break;
            case 9:  deleteStudent();         break;
            case 10: scheduleMeeting();       break;
            case 11: scheduleWorkshop();      break;
            case 12: printEventsByTitle();    break;
            case 13: printEventsByStudent();  break;
            case 14: printWorkshopStudents(); break;
            case 15: system.printAllEventsAlphabetically(); break;
            case 0:  break;
            default: System.out.println("Invalid choice.");
        }
    }

    static void addStudent() {
        System.out.print("Enter ID: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Enter full name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Enter major: ");
        String major = scanner.nextLine().trim();
        System.out.print("Enter year level: ");
        int year = Integer.parseInt(scanner.nextLine().trim());
        boolean added = system.addStudent(new Student(id, name, email, major, year));
        System.out.println(added ? "Student added!" : "Failed: duplicate ID.");
    }

    static void searchById() {
        System.out.print("Enter student ID: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        IStudent s = system.searchStudentById(id);
        System.out.println(s != null ? s : "Student not found.");
    }

    static void searchByEmail() {
        System.out.print("Enter email: ");
        String email = scanner.nextLine().trim();
        IStudent s = system.searchStudentByEmail(email);
        System.out.println(s != null ? s : "Student not found.");
    }

    static void printByMajor() {
        System.out.print("Enter major: ");
        system.printStudentsByMajor(scanner.nextLine().trim());
    }

    static void printByYearLevel() {
        System.out.print("Enter year level: ");
        system.printStudentsByYearLevel(Integer.parseInt(scanner.nextLine().trim()));
    }

    static void printByName() {
        System.out.print("Enter full name: ");
        system.printStudentsByName(scanner.nextLine().trim());
    }

    static void printByPartialName() {
        System.out.print("Enter partial name: ");
        system.printStudentsByPartialName(scanner.nextLine().trim());
    }

    static void deleteStudent() {
        System.out.print("Enter student ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        boolean deleted = system.deleteStudent(id);
        System.out.println(deleted ? "Student deleted." : "Student not found.");
    }

    static void scheduleMeeting() {
        System.out.print("Title: ");       String title = scanner.nextLine().trim();
        System.out.print("Location: ");    String loc   = scanner.nextLine().trim();
        System.out.print("Start (MM/DD/YYYY HH:MM): ");
        IDateTime start = parseInput(scanner.nextLine().trim());
        System.out.print("End   (MM/DD/YYYY HH:MM): ");
        IDateTime end   = parseInput(scanner.nextLine().trim());
        System.out.print("Student ID: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        boolean ok = system.scheduleMeeting(title, start, end, loc, id);
        System.out.println(ok ? "Meeting scheduled!" : "Failed: conflict or student not found.");
    }

    static void scheduleWorkshop() {
        System.out.print("Title: ");       String title = scanner.nextLine().trim();
        System.out.print("Location: ");    String loc   = scanner.nextLine().trim();
        System.out.print("Start (MM/DD/YYYY HH:MM): ");
        IDateTime start = parseInput(scanner.nextLine().trim());
        System.out.print("End   (MM/DD/YYYY HH:MM): ");
        IDateTime end   = parseInput(scanner.nextLine().trim());
        System.out.print("Enter student IDs (comma-separated): ");
        String[] parts = scanner.nextLine().trim().split(",");
        int[] ids = new int[parts.length];
        for (int i = 0; i < parts.length; i++)
            ids[i] = Integer.parseInt(parts[i].trim());
        boolean ok = system.scheduleWorkshop(title, start, end, loc, ids);
        System.out.println(ok ? "Workshop scheduled!" : "Failed: conflict or student not found.");
    }

    static void printEventsByTitle() {
        System.out.print("Enter title: ");
        system.printEventDetailsByTitle(scanner.nextLine().trim());
    }

    static void printEventsByStudent() {
        System.out.print("Enter student full name: ");
        system.printEventDetailsByStudentName(scanner.nextLine().trim());
    }

    static void printWorkshopStudents() {
        System.out.print("Enter workshop title: ");
        system.printWorkshopStudents(scanner.nextLine().trim());
    }

    // Parses "MM/DD/YYYY HH:MM" into a DateTime object
    static IDateTime parseInput(String input) {
        String[] parts = input.split(" ");
        String[] date  = parts[0].split("/");
        String[] time  = parts[1].split(":");
        return new DateTime(
            Integer.parseInt(date[2]), Integer.parseInt(date[0]),
            Integer.parseInt(date[1]), Integer.parseInt(time[0]),
            Integer.parseInt(time[1])
        );
    }
}