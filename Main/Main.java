package Main;

import skillmatch.Client;
import skillmatch.Freelancer;
import Task.Task;
import Exception.ClosedTaskEditException;
import Exception.DuplicateApplicationException;
import Exception.InvalidTaskException;
import Exception.NoApplicantsException;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    // made public so other packages can access these shared arrays/statics
    public static Scanner sc = new Scanner(System.in);
    public static Task[] tasks = new Task[50];
    public static int taskCount = 0;
    public static int taskCounter = 1;

    public static skillmatch.User[] users = new skillmatch.User[50];
    public static int userCount = 0;

    public static void main(String[] args) {
        while (true) {
            try {
                System.out.println("\n========= MAIN MENU =========");
                System.out.println("1. Client");
                System.out.println("2. Freelancer");
                System.out.println("3. Exit");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1 -> clientMenu();
                    case 2 -> freelancerMenu();
                    case 3 -> {
                        System.out.println("Exiting program... 👋");
                        return;
                    }
                    default -> System.out.println("⚠ Invalid choice! Try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("⚠ Please enter a valid number!");
                sc.nextLine();
            }
        }
    }

    public static void clientMenu() {
        System.out.print("\nEnter Client name: ");
        String name = sc.nextLine();
        Client client = getOrCreateClient(name);

        while (true) {
            try {
                System.out.println("\n===== CLIENT MENU =====");
                System.out.println("1. Create Task");
                System.out.println("2. View All Tasks");
                System.out.println("3. Update Task");
                System.out.println("4. View Applicants for My Tasks");
                System.out.println("5. Assign Task to Freelancer");
                System.out.println("6. Back to Main Menu");
                System.out.print("Enter choice: ");
                int ch = sc.nextInt();
                sc.nextLine();

                switch (ch) {
                    case 1 -> client.createTask();
                    case 2 -> client.viewTasks();
                    case 3 -> {
                        try {
                            client.updateTask();
                        } catch (ClosedTaskEditException | InvalidTaskException e) {
                            System.out.println("⚠ " + e.getMessage());
                        }
                    }
                    case 4 -> {
                        try {
                            client.viewApplicants();
                        } catch (InvalidTaskException e) {
                            System.out.println("⚠ " + e.getMessage());
                        }
                    }
                    case 5 -> {
                        try {
                            client.assignTask();
                        } catch (InvalidTaskException | NoApplicantsException e) {
                            System.out.println("⚠ " + e.getMessage());
                        }
                    }
                    case 6 -> { return; }
                    default -> System.out.println("⚠ Invalid option!");
                }
            } catch (InputMismatchException e) {
                System.out.println("⚠ Please enter a valid number!");
                sc.nextLine();
            }
        }
    }

    public static void freelancerMenu() {
        System.out.print("\nEnter Freelancer name: ");
        String name = sc.nextLine();
        Freelancer freelancer = getOrCreateFreelancer(name);

        while (true) {
            try {
                System.out.println("\n===== FREELANCER MENU =====");
                System.out.println("1. View All Tasks");
                System.out.println("2. Apply for Task");
                System.out.println("3. View My Applications");
                System.out.println("4. Back to Main Menu");
                System.out.print("Enter choice: ");
                int ch = sc.nextInt();
                sc.nextLine();

                switch (ch) {
                    case 1 -> freelancer.viewTasks();
                    case 2 -> {
                        try {
                            freelancer.applyForTask();
                        } catch (DuplicateApplicationException | InvalidTaskException e) {
                            System.out.println("⚠ " + e.getMessage());
                        }
                    }
                    case 3 -> freelancer.viewMyApplications();
                    case 4 -> { return; }
                    default -> System.out.println("⚠ Invalid option!");
                }
            } catch (InputMismatchException e) {
                System.out.println("⚠ Please enter a valid number!");
                sc.nextLine();
            }
        }
    }

    // helpers
    public static Client getOrCreateClient(String name) {
        for (int i = 0; i < userCount; i++) {
            if (users[i] instanceof Client && users[i].name.equalsIgnoreCase(name)) {
                return (Client) users[i];
            }
        }
        Client c = new Client(name);
        users[userCount++] = c;
        return c;
    }

    public static Freelancer getOrCreateFreelancer(String name) {
        for (int i = 0; i < userCount; i++) {
            if (users[i] instanceof Freelancer && users[i].name.equalsIgnoreCase(name)) {
                return (Freelancer) users[i];
            }
        }
        Freelancer f = new Freelancer(name);
        users[userCount++] = f;
        return f;
    }

    public static void viewTasksStatic() {
        if (taskCount == 0) {
            System.out.println("No tasks available.");
            return;
        }
        for (int i = 0; i < taskCount; i++) tasks[i].displayTask();
    }

    public static Task findTaskById(int id) {
        for (int i = 0; i < taskCount; i++) if (tasks[i].id == id) return tasks[i];
        return null;
    }
}