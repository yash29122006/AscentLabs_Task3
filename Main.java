import java.util.*;

abstract class Member {

    private final String name;
    private final String id;

    Member(String name, String id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    abstract String role();

    abstract String responsibility();

    abstract void performDuty();
}

class President extends Member {

    President(String n, String i) {
        super(n, i);
    }

    String role() {
        return "President";
    }

    String responsibility() {
        return "Leads club and makes decisions";
    }

    void performDuty() {
        System.out.println(getName() + " is conducting a club leadership meeting.");
    }
}

class VicePresident extends Member {

    VicePresident(String n, String i) {
        super(n, i);
    }

    String role() {
        return "Vice President";
    }

    String responsibility() {
        return "Assists president in club management";
    }

    void performDuty() {
        System.out.println(getName() + " is coordinating club activities with the president.");
    }
}

class Treasurer extends Member {

    Treasurer(String n, String i) {
        super(n, i);
    }

    String role() {
        return "Treasurer";
    }

    String responsibility() {
        return "Manages budgets and records";
    }

    void performDuty() {
        System.out.println(getName() + " is reviewing the club's financial records.");
    }
}

class Volunteer extends Member {

    Volunteer(String n, String i) {
        super(n, i);
    }

    String role() {
        return "Volunteer";
    }

    String responsibility() {
        return "Supports events and activities";
    }

    void performDuty() {
        System.out.println(getName() + " is helping with event arrangements.");
    }
}

class Secretary extends Member {

    Secretary(String n, String i) {
        super(n, i);
    }

    String role() {
        return "Secretary";
    }

    String responsibility() {
        return "Maintains meeting minutes and records";
    }

    void performDuty() {
        System.out.println(getName() + " is preparing the meeting minutes.");
    }
}

class EventCoordinator extends Member {

    EventCoordinator(String n, String i) {
        super(n, i);
    }

    String role() {
        return "Event Coordinator";
    }

    String responsibility() {
        return "Plans and organizes club events";
    }

    void performDuty() {
        System.out.println(getName() + " is planning the upcoming club event.");
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<Member> members = new ArrayList<>();

        System.out.println("===== CLUB MEMBER MANAGEMENT SYSTEM =====");

        System.out.print("Enter number of members to add: ");
        int n;

        if (!sc.hasNextInt()) {
            System.out.println("Invalid input! Please enter a number.");
            sc.close();
            return;
        }

        n = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= n; i++) {

            System.out.println("\n----- Add Member " + i + " -----");

            System.out.print("Enter member name: ");
            String name = sc.nextLine();

            System.out.print("Enter member ID: ");
            String id = sc.nextLine();

            System.out.println("\nSelect Role:");
            System.out.println("1. President");
            System.out.println("2. Vice President");
            System.out.println("3. Treasurer");
            System.out.println("4. Volunteer");
            System.out.println("5. Secretary");
            System.out.println("6. Event Coordinator");

            System.out.print("Enter role choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid role input! Skipping member.");
                sc.nextLine();
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine();

            Member member = null;

            switch (choice) {

                case 1:
                    member = new President(name, id);
                    break;

                case 2:
                    member = new VicePresident(name, id);
                    break;

                case 3:
                    member = new Treasurer(name, id);
                    break;

                case 4:
                    member = new Volunteer(name, id);
                    break;

                case 5:
                    member = new Secretary(name, id);
                    break;

                case 6:
                    member = new EventCoordinator(name, id);
                    break;

                default:
                    System.out.println("Invalid role! Member not added.");
            }

            if (member != null) {
                members.add(member);
                System.out.println("Member added successfully!");
            }
        }
        System.out.println("\n\n========== CLUB MEMBER MANAGEMENT ==========");

        System.out.printf("%-22s %-10s %-20s %-45s%n",
                "NAME", "ID", "ROLE", "RESPONSIBILITY");

        System.out.println("-----------------------------------------------------------------------------------------------");

        for (Member m : members) {

            System.out.printf("%-22s %-10s %-20s %-45s%n",
                    m.getName(),
                    m.getId(),
                    m.role(),
                    m.responsibility());
        }

        sc.close();
    }
}