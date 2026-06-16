public class MVCPatternTest {

    public static void main(String[] args) {

        // Create model
        Student student = new Student("Deepika", 101, "A");

        // Create view
        StudentView view = new StudentView();

        // Create controller
        StudentController controller = new StudentController(student, view);

        // Show initial data
        controller.updateView();

        System.out.println();

        // Update data using controller
        controller.setStudentName("Sai Deepika");
        controller.setStudentGrade("A+");

        // Show updated data
        controller.updateView();
    }
}