public class User {
    String name;
    TaskList taskList;  // Linked list to store the tasks

    // Constructor to initialize user with a name
    public User(String name) {
        this.name = name;
        this.taskList = new TaskList();
    }

    // Method to add a task to the user's to-do list
    public void addTask(String description) {
        taskList.addTask(new Task(description));
    }

    // Method to change the status of a task (Pending/Completed)
    public boolean changeTaskStatus(String description) {
        return taskList.toggleTaskStatus(description);
    }

    // Method to print all tasks of the user
    public void printTasks() {
        System.out.println("Tasks for " + name + ":");
        taskList.printTasks();
    }
}
