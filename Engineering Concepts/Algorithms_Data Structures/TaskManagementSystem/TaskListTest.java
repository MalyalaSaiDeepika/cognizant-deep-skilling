public class TaskListTest {

    Task head = null;

    public static void main(String[] args) {

        TaskListTest list = new TaskListTest();

        list.addTask(new Task(1, "Study DSA", "Pending"));
        list.addTask(new Task(2, "Complete Assignment", "In Progress"));
        list.addTask(new Task(3, "Submit Project", "Pending"));

        System.out.println("\n--- All Tasks ---");
        list.traverseTasks();

        System.out.println("\n--- Search Task (ID = 2) ---");
        list.searchTask(2);

        System.out.println("\n--- Delete Task (ID = 1) ---");
        list.deleteTask(1);

        System.out.println("\n--- After Deletion ---");
        list.traverseTasks();
    }

    // ADD TASK
    public void addTask(Task newTask) {

        if (head == null) {
            head = newTask;
        } else {
            Task temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newTask;
        }
    }

    // TRAVERSE
    public void traverseTasks() {

        Task temp = head;

        while (temp != null) {
            temp.display();
            temp = temp.next;
        }
    }

    // SEARCH
    public void searchTask(int id) {

        Task temp = head;

        while (temp != null) {
            if (temp.taskId == id) {
                temp.display();
                return;
            }
            temp = temp.next;
        }

        System.out.println("Task not found");
    }

    // DELETE
    public void deleteTask(int id) {

        if (head == null) return;

        if (head.taskId == id) {
            head = head.next;
            System.out.println("Task deleted successfully");
            return;
        }

        Task temp = head;

        while (temp.next != null && temp.next.taskId != id) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Task not found");
        } else {
            temp.next = temp.next.next;
            System.out.println("Task deleted successfully");
        }
    }
}