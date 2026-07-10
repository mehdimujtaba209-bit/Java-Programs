import java.util.Scanner;
import java.util.ArrayList;

class ToDoList {
    public static Scanner sc=new Scanner(System.in);
    public static ArrayList<String> Tasks = new ArrayList<>();

    public static void main(String[] args) {

        while(true) {
            displayMenu();

            int selection=sc.nextInt();
            sc.nextLine();

            switch(selection) {
                case 1:
                    addTask();
                    break;
                case 2:
                    deleteTask();
                    break;
                case 3:
                    viewTasks();
                    break;
                case 4:
                    markComplete();
                    break;
                case 5:
                    System.out.println("Exiting... Goodbye!");
                    return;
                default:
                    System.out.println("Invalid Selection... Please try again.");
            }
        }
    }
    public static void displayMenu() {
        System.out.println("\n==To-Do List Menu==");
        System.out.println("1. Add a Task.");
        System.out.println("2. Delete a Task.");
        System.out.println("3. View all Current Tasks.");
        System.out.println("4. Mark a Task as Completed.");
        System.out.println("5. Exit.");
        System.out.println("Enter your choice:");
    }
    public static void addTask() {
        System.out.println("Enter the name of the Task:");
        String name=sc.nextLine();
        Tasks.add(name);
        System.out.println("Task added Successfully.");

    }
    public static void deleteTask() {
        if(Tasks.isEmpty()) {
            System.out.println("There are no Tasks.");
            return;
        }
        viewTasks();
        System.out.println("Enter the task no. to be deleted.");
        int taskNumber=sc.nextInt();
        sc.nextLine();

        if(taskNumber<=0 || taskNumber>Tasks.size()) {
            System.out.println("Invalid task number. Please try again.");
        }
        else {
            Tasks.remove(taskNumber-1);
            System.out.println("Task deleted Successfully.");
        }
        
    }
    public static void viewTasks() {
        if(Tasks.isEmpty()) {
            System.out.println("There are no Tasks.");
            return;
        }
        System.out.println("\n==Your Tasks==");
        for(int i=0; i<Tasks.size(); i++) {
            System.out.println((i+1) + "." + Tasks.get(i));
        }

    }
    public static void markComplete() {
        if(Tasks.isEmpty()) {
            System.out.println("There are no Tasks.");
            return;
        }
        viewTasks();
        System.out.println("Enter the task no. to be marked as Complete.");
        int taskNumber=sc.nextInt();
        sc.nextLine();

        if(taskNumber<=0 || taskNumber>Tasks.size()) {
            System.out.println("Invalid task number. Please try again.");
        }
        else {
            String completedTask=Tasks.get(taskNumber-1) + "[Completed]";
            Tasks.set(taskNumber-1, completedTask);
            System.out.println("Task successfully marked as Completed.");
        }
    }
}
