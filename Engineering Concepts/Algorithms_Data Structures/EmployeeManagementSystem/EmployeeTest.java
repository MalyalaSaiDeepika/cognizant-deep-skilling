public class EmployeeTest {

    static Employee[] employees = new Employee[5];
    static int count = 0;

    public static void main(String[] args) {

        // ADD employees
        addEmployee(new Employee(1, "Deepika", "Developer", 50000));
        addEmployee(new Employee(2, "Rahul", "Tester", 40000));
        addEmployee(new Employee(3, "Anu", "Manager", 80000));

        System.out.println("\n--- All Employees ---");
        traverseEmployees();

        System.out.println("\n--- Search Employee (ID = 2) ---");
        searchEmployee(2);

        System.out.println("\n--- Delete Employee (ID = 1) ---");
        deleteEmployee(1);

        System.out.println("\n--- After Deletion ---");
        traverseEmployees();
    }

    // ADD
    public static void addEmployee(Employee emp) {
        employees[count++] = emp;
    }

    // TRAVERSE
    public static void traverseEmployees() {
        for (int i = 0; i < count; i++) {
            employees[i].display();
        }
    }

    // SEARCH
    public static void searchEmployee(int id) {
        for (int i = 0; i < count; i++) {
            if (employees[i].employeeId == id) {
                employees[i].display();
                return;
            }
        }
        System.out.println("Employee not found");
    }

    // DELETE
    public static void deleteEmployee(int id) {
        for (int i = 0; i < count; i++) {
            if (employees[i].employeeId == id) {

                for (int j = i; j < count - 1; j++) {
                    employees[j] = employees[j + 1];
                }

                count--;
                System.out.println("Employee deleted successfully");
                return;
            }
        }
        System.out.println("Employee not found");
    }
}