//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {
    private static final library.Library library = new library.Library ();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int option;
        do {
            printMenu();
            option = readInt("Choose an option: ");

            switch (option) {
                case 1 -> handleAddItem();
                case 2 -> handleRegisterMember();
                case 3 -> handleDisplayItems();
                case 4 -> handleDisplayMembers();
                case 5 -> handleBorrowItem();
                case 6 -> handleReturnItem();
                case 0 -> System.out.println("Exiting Library System. Goodbye!");
                default -> System.out.println("Invalid option. Please choose a number from 0 to 6.");
            }
            System.out.println();
        } while (option != 0);

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("========= Library Menu =========");
        System.out.println("1. Add item");
        System.out.println("2. Register member");
        System.out.println("3. Display items");
        System.out.println("4. Display members");
        System.out.println("5. Borrow item");
        System.out.println("6. Return item");
        System.out.println("0. Exit");
        System.out.println("================================");
    }
    private static void handleAddItem() {
        System.out.println("Select item type: 1. Book | 2. Magazine | 3. DVD");
        int type = readInt("Item type: ");
        if (type < 1 || type > 3) {
            System.out.println("Invalid item type. Operation cancelled.");
            return;
        }

        int id = readInt("Enter item ID (positive number): ");
        if (id <= 0) {
            System.out.println("Invalid ID: must be greater than 0.");
            return;
        }
        if (library.findItem(id) != null) {
            System.out.println("Invalid ID: an item with ID " + id + " already exists.");
            return;
        }

        String title = readNonBlankString("Enter title: ");
        if (title == null) return;

        library.LibraryItem item = null;
        if (type == 1) {
            String author = readNonBlankString("Enter author: ");
            if (author == null) return;
            item = new library.Book(id, title, author);
        } else if (type == 2) {
            int issueNumber = readInt("Enter issue number (positive): ");
            if (issueNumber <= 0) {
                System.out.println("Invalid issue number: must be greater than 0.");
                return;
            }
            item = new library.Magazine(id, title, issueNumber);
        } else {
            int durationMinutes = readInt("Enter duration in minutes (positive): ");
            if (durationMinutes <= 0) {
                System.out.println("Invalid duration: must be greater than 0.");
                return;
            }
            item = new library.DVD(id, title, durationMinutes);
        }

        if (library.addItem(item)) {
            System.out.println("Success: Added -> " + item.getSummary());
        }
    }

    private static void handleRegisterMember() {
        System.out.println("Select member type: 1. Student | 2. Teacher");
        int type = readInt("Member type: ");
        if (type != 1 && type != 2) {
            System.out.println("Invalid member type. Operation cancelled.");
            return;
        }

        int id = readInt("Enter member ID (positive number): ");
        if (id <= 0) {
            System.out.println("Invalid ID: must be greater than 0.");
            return;
        }
        if (library.findMember(id) != null) {
            System.out.println("Invalid ID: a member with ID " + id + " already exists.");
            return;
        }

        String name = readNonBlankString("Enter member name: ");
        if (name == null) return;

        members.Member member = null;
        if (type == 1) {
            int grade = readInt("Enter student grade (1 to 12): ");
            if (grade < 1 || grade > 12) {
                System.out.println("Invalid grade: must be between 1 and 12.");
                return;
            }
            member = new members.Student(id, name, grade);
        } else {
            String department = readNonBlankString("Enter teacher department: ");
            if (department == null) return;
            member = new members.Teacher(id, name, department);
        }

        if (library.registerMember(member)) {
            System.out.println("Success: Registered -> " + member.getSummary());
        }
    }
    private static void handleDisplayItems() {
        library.displayItems();
    }

    // Option 4: Display members
    private static void handleDisplayMembers() {
        library.displayMembers();
    }
    private static void handleBorrowItem() {
        int memberId = readInt("Enter member ID: ");
        int itemId = readInt("Enter item ID: ");

        if (library.borrowItem(memberId, itemId)) {
            System.out.println("Success: Item " + itemId + " borrowed by member " + memberId + ".");
        }
    }
    private static void handleReturnItem() {
        int memberId = readInt("Enter member ID: ");
        int itemId = readInt("Enter item ID: ");
        int daysLate = readInt("Enter whole late days (0 if on time): ");

        double fee = library.returnItem(memberId, itemId, daysLate);
        if (fee >= 0) {
            System.out.println("Success: Item " + itemId + " returned by member " + memberId + ".");
            System.out.printf("Late Fee: EGP %.2f%n", fee);
        }
    }
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter whole digits only.");
            }
        }
    }

    private static String readNonBlankString(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        if (input.isEmpty()) {
            System.out.println("Invalid input: required text cannot be blank.");
            return null;
        }
        return input;
    }
}

