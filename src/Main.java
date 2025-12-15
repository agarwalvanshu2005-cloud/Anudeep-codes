import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TaskDAO dao = new TaskDAO();
        
        while (true) {
            System.out.println("\n--- TO DO LIST ---");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Task Completed");
            System.out.println("4. Exit");
            System.out.print("Choose: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Enter task title: ");
                    String title = sc.nextLine();
                    dao.addTask(title);
                    break;

                case 2:
                    dao.viewTasks();
                    break;

                case 3:
                    System.out.print("Enter task ID: ");
                    int id = sc.nextInt();
                    dao.markCompleted(id);
                    break;

                case 4:
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }

    }
}
