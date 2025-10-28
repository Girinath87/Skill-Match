package Task;

public class Task {
    // make fields public so Main & other packages can access easily
    public int id;
    public String title;
    public String description;
    public double budget;
    public String owner;
    public boolean isClosed = false;

    // simple applicants storage
    public String[] applicants = new String[20];
    public int applicantsCount = 0;

    public String assignedFreelancer = null;

    public Task(int id, String title, String description, double budget, String owner) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.owner = owner;
    }

    public void displayTask() {
        System.out.println("--------------------------------");
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Desc : " + description);
        System.out.println("Budget: " + budget);
        System.out.println("Owner: " + owner);
        System.out.println("Status: " + (isClosed ? "Closed (assigned to " + assignedFreelancer + ")" : "Open"));
    }
}