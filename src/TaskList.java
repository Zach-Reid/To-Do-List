public class TaskList {
    private TaskNode head;

    // Inner class for the node structure in the linked list
    private class TaskNode {
        Task task;
        TaskNode next;

        public TaskNode(Task task) {
            this.task = task;
            this.next = null;
        }
    }

    // Method to add a task to the list
    public void addTask(Task task) {
        TaskNode newNode = new TaskNode(task);
        if (head == null) {
            head = newNode;
        } else {
            TaskNode current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    // Method to toggle the status of a task
    public boolean toggleTaskStatus(String description) {
        TaskNode current = head;
        while (current != null) {
            if (current.task.description.equals(description)) {
                current.task.isCompleted = !current.task.isCompleted; // Toggle status
                System.out.println("Task status updated: " + description);
                return true;
            }
            current = current.next;
        }
        System.out.println("Task not found: " + description);
        return false;
    }

    // Method to print all tasks in the list
    public void printTasks() {
        TaskNode current = head;
        if (current == null) {
            System.out.println("No tasks available.");
            return;
        }
        while (current != null) {
            current.task.displayTask();
            current = current.next;
        }
    }
}
