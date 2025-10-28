package skillmatch;

import Main.Main;
import Task.Task;
import Exception.DuplicateApplicationException;
import Exception.InvalidTaskException;

public class Freelancer extends User {

    public Freelancer(String name) {
        super(name);
    }

    public void viewTasks() {
        Main.viewTasksStatic();
    }

    public void applyForTask() throws DuplicateApplicationException, InvalidTaskException {
        if (Main.taskCount == 0) {
            System.out.println("No tasks available to apply.");
            return;
        }
        System.out.print("Enter Task ID to apply: ");
        int id = Integer.parseInt(Main.sc.nextLine());
        Task t = Main.findTaskById(id);
        if (t == null) throw new InvalidTaskException("Task not found");
        if (t.isClosed) throw new InvalidTaskException("Cannot apply to closed task.");
        // check duplicate
        for (int i = 0; i < t.applicantsCount; i++) {
            if (t.applicants[i].equalsIgnoreCase(this.name)) {
                throw new DuplicateApplicationException("You have already applied for this task.");
            }
        }
        t.applicants[t.applicantsCount++] = this.name;
        System.out.println("✅ Applied to task " + t.id);
    }

    public void viewMyApplications() {
        boolean found = false;
        System.out.println("My applications:");
        for (int i = 0; i < Main.taskCount; i++) {
            Task t = Main.tasks[i];
            for (int j = 0; j < t.applicantsCount; j++) {
                if (t.applicants[j].equalsIgnoreCase(this.name)) {
                    System.out.printf("Task ID %d - %s (Owner: %s)%n", t.id, t.title, t.owner);
                    found = true;
                }
            }
        }
        if (!found) System.out.println("No applications found.");
    }
}