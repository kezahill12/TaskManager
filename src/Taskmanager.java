import java.util.ArrayList;
import java.util.Collections;

public class Taskmanager {

    class InvalidTaskException
            extends Exception {
        public InvalidTaskException(String message) {
            super(message);
        }
    }

        private ArrayList<String> tasks;

        public Taskmanager() {
            tasks = new ArrayList<>();
        }

        public void addTask(String task) throws InvalidTaskException {
            if (task == null || task.trim().isEmpty()) {
                throw new InvalidTaskException("Task cannot be empty");
            }
            tasks.add(task);
            System.out.println("Task added: " + task);
        }

        public void sortTasks() {
            Collections.sort(tasks);
            System.out.println("Tasks sorted alphabetically");
        }

        public int searchTask(String task) {
            return tasks.indexOf(task);
        }

        public boolean removeTask(String task) {
            return tasks.remove(task);
        }

        public String longestTask() {
            if (tasks.isEmpty()) return null;
            String longest = tasks.get(0);
            for (String t : tasks) {
                if (t.length() > longest.length()) {
                    longest = t;
                }
            }
            return longest;
        }

        public String getTask(int index) {
            try {
                return tasks.get(index);
            } catch (IndexOutOfBoundsException e) {
                System.out.println("Error: Invalid index " + index);
                return null;
            }
        }

        public void displayTasks() {
            System.out.println("Tasks list:");
            for (int i = 0; i < tasks.size(); i++) {
                System.out.println(i + ": " + tasks.get(i));
            }
            System.out.println();
        }

        public static void main(String[] args) {
            Taskmanager manager = new Taskmanager();

            try {
                manager.addTask("Write report");
                manager.addTask("Email John");
                manager.addTask("Code homework");
                manager.addTask("Buy groceries");
                manager.addTask("Read book");
                manager.addTask("");
            } catch (InvalidTaskException e) {
                System.out.println("Error: " + e.getMessage());
            } finally {
                System.out.println("Task entry attempt finished\n");
            }

            manager.displayTasks();
            manager.sortTasks();
            manager.displayTasks();

            String searchTask = "Code homework";
            int index = manager.searchTask(searchTask);
            if (index != -1) {
                System.out.println("Task found at index: " + index);
            } else {
                System.out.println("Task not found: " + searchTask);
            }

            if (manager.removeTask("Email John")) {
                System.out.println("Task removed: Email John");
            } else {
                System.out.println("Task not found to remove");
            }

            manager.displayTasks();

            System.out.println("Longest task: " + manager.longestTask());

            System.out.println("Task at index 2: " + manager.getTask(2));
            System.out.println("Task at index 10: " + manager.getTask(10));
        }
    }

