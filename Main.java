import java.util.*;

abstract class Member {

    private final String name, id;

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
}

public class Main {

    public static void main(String[] args) {

        List<Member> members = List.of(
                new President("Yashkumar Gupta", "C001"),
                new Treasurer("Ayush Gupta", "C002"),
                new Volunteer("Aman Gupta", "C003"),
                new VicePresident("Himanshu Gupta", "C004"),
                new Secretary("Rahul Sharma", "C005"),
                new EventCoordinator("Rohan Patel", "C006"));

        System.out.println("---------------------------CLUB MEMBER MANAGEMENT------------------------------------ ");

        System.out.printf("%-22s %-10s %-20s %-45s%n", "NAME", "ID", "ROLE", "RESPONSIBILITY");
        System.out.println("-------------------------------------------------------------------------------------");

        for (Member m : members) {
            System.out.printf("%-22s %-10s %-20s %-45s%n",
                    m.getName(), m.getId(), m.role(), m.responsibility());
        }
    }
}
