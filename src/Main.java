import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Use try-with-resources to automatically close the scanner
        try (Scanner scanner = new Scanner(System.in)) {

            // Create an ArrayList to store users
            ArrayList<User> users = new ArrayList<>();

            while (true) {
                // Display menu options
                System.out.println("\n--- To-Do List Manager ---");
                System.out.println("1. Add a new user");
                System.out.println("2. Add a task to a user");
                System.out.println("3. Change task status");
                System.out.println("4. View all tasks");
                System.out.println("5. Exit");
                System.out.print("Please select an option: ");
                int choice = scanner.nextInt();
                scanner.nextLine(); // consume the newline character

                // Modernized switch with arrow syntax (Java 12+)
                switch (choice) {
                    case 1 -> {
                        // Add a new user
                        System.out.print("Enter the name of the new user: ");
                        String userName = scanner.nextLine();
                        users.add(new User(userName));
                        System.out.println("User " + userName + " added successfully.");
                    }

                    case 2 -> {
                        // Add a task to a user
                        System.out.print("Enter the name of the user to add a task for: ");
                        String userName = scanner.nextLine();

                        // Find the user
                        User user = findUser(users, userName);
                        if (user != null) {
                            System.out.print("Enter task description: ");
                            String taskDescription = scanner.nextLine();
                            user.addTask(taskDescription);
                            System.out.println("Task added to " + userName + "'s to-do list.");
                        } else {
                            System.out.println("User not found.");
                        }
                    }

                    case 3 -> {
                        // Change task status (Pending/Completed)
                        System.out.print("Enter the name of the user to change task status: ");
                        String userName = scanner.nextLine();

                        // Find the user
                        User user = findUser(users, userName);
                        if (user != null) {
                            System.out.print("Enter task description to change status: ");
                            String taskDescription = scanner.nextLine();

                            // Find task and toggle status
                            if (!user.changeTaskStatus(taskDescription)) {
                                System.out.println("Task not found or invalid description.");
                            }
                        } else {
                            System.out.println("User not found.");
                        }
                    }

                    case 4 -> {
                        // View all tasks for each user
                        for (User u : users) {
                            u.printTasks();
                        }
                    }

                    case 5 -> {
                        // Exit the program
                        System.out.println("Exiting To-Do List Manager. Goodbye!");
                        return; // Exit the program
                    }

                    default -> {
                        System.out.println("Invalid option. Please try again.");
                    }
                }
            }
        }
    }

    // Helper method to find a user by name
    public static User findUser(ArrayList<User> users, String name) {
        for (User user : users) {
            if (user.name.equals(name)) {
                return user;
            }
        }
        return null;
    }
}
