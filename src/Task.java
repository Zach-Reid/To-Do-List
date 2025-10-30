public class Task {
    String description;
    boolean isCompleted;

    // Constructor to initialize a task with a description and default status as pending
    public Task(String description) {
        this.description = description;
        this.isCompleted = false;
    }

    // Method to display the task
    public void displayTask() {
        String status = isCompleted ? "Completed" : "Pending";
        System.out.println("- " + description + " [" + status + "]");
    }
}
