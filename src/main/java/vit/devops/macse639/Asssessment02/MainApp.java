package vit.devops.macse639.Asssessment02;

public class MainApp {

    public static void main(String[] args) {

        Project project = new Project();
        Report report = new Report();
        Employee employee = new Employee();

        project.addProject();
        report.generateReport();
        employee.addEmployee();
    }
}
