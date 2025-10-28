package skillmatch;

import Main.Main;
import Task.Task;
import Exception.ClosedTaskEditException;
import Exception.InvalidTaskException;
import Exception.NoApplicantsException;

import java.util.Scanner;

public class Client extends User {

    public Client(String name) {
        super(name);
    }

    public void createTask() {
        Scanner sc = Main.sc;
        System.out.print("Enter task title: ");
        String title = sc.nextLine();
        System.out.print("Enter task description: ");
        String desc = sc.nextLine();
        System.out.print("Enter budget: ");
        double budget = 0;
        try {
            budget = Double.parseDouble(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number, budget set to 0.");
        }
        Task t = new Task(Main.taskCounter++, title, desc, budget, this.name);
        Main.tasks[Main.taskCount++] = t;
        System.out.println("✅ Task created with ID: " + t.id);
    }

    public void viewTasks() {
        Main.viewTasksStatic();
    }

    // allow editing title/description/budget only if not closed
    public void updateTask() throws InvalidTaskException, ClosedTaskEditException {
        Scanner sc = Main.sc;
        System.out.print("Enter Task ID to update: ");
        int id = Integer.parseInt(sc.nextLine());
        Task t = Main.findTaskById(id);
        if (t == null) throw new InvalidTaskException("Task not found");
        if (!t.owner.equalsIgnoreCase(this.name)) throw new InvalidTaskException("You are not the owner of this task.");
        if (t.isClosed) throw new ClosedTaskEditException("Task is closed and cannot be edited.");

        System.out.print("New title (leave blank to keep): ");
        String title = sc.nextLine();
        if (!title.isBlank()) t.title = title;
        System.out.print("New description (leave blank to keep): ");
        String desc = sc.nextLine();
        if (!desc.isBlank()) t.description = desc;
        System.out.print("New budget (leave blank to keep): ");
        String bud = sc.nextLine();
        if (!bud.isBlank()) {
            try {
                t.budget = Double.parseDouble(bud);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number, budget unchanged.");
            }
        }
        System.out.println("✅ Task updated.");
    }

    // lists applicants for a task owned by this client
    public void viewApplicants() throws InvalidTaskException {
        Scanner sc = Main.sc;
        System.out.print("Enter Task ID to view applicants: ");
        int id = Integer.parseInt(sc.nextLine());
        Task t = Main.findTaskById(id);
        if (t == null) throw new InvalidTaskException("Task not found");
        if (!t.owner.equalsIgnoreCase(this.name)) throw new InvalidTaskException("You are not the owner of this task.");
        if (t.applicantsCount == 0) {
            System.out.println("No applicants yet.");
            return;
        }
        System.out.println("Applicants for Task ID " + t.id + ":");
        for (int i = 0; i < t.applicantsCount; i++) {
            System.out.println(" - " + t.applicants[i]);
        }
    }

    // assign first applicant (simple)
    public void assignTask() throws InvalidTaskException, NoApplicantsException {
        Scanner sc = Main.sc;
        System.out.print("Enter Task ID to assign: ");
        int id = Integer.parseInt(sc.nextLine());
        Task t = Main.findTaskById(id);
        if (t == null) throw new InvalidTaskException("Task not found");
        if (!t.owner.equalsIgnoreCase(this.name)) throw new InvalidTaskException("You are not the owner of this task.");
        if (t.applicantsCount == 0) throw new NoApplicantsException("No applicants for this task.");
        if (t.isClosed) {
            System.out.println("Task already assigned/closed.");
            return;
        }
        // show applicants and let owner pick
        System.out.println("Applicants:");
        for (int i = 0; i < t.applicantsCount; i++) {
            System.out.println((i+1) + ". " + t.applicants[i]);
        }
        System.out.print("Enter number of applicant to assign (1-" + t.applicantsCount + "): ");
        int choice = Integer.parseInt(sc.nextLine());
        if (choice < 1 || choice > t.applicantsCount) {
            System.out.println("Invalid choice.");
            return;
        }
        String assignee = t.applicants[choice-1];
        t.assignedFreelancer = assignee;
        t.isClosed = true;
        System.out.println("✅ Task " + t.id + " assigned to " + assignee);
    }
}