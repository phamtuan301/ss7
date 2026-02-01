class Employee {
    String employeeID;
    String employeeName;
    double salary;
    public Employee() {
        this.employeeID = "";
        this.employeeName = "";
        this.salary = 0;
    }
    public Employee(String employeeID, String employeeName) {
        this.employeeID = employeeID;
        this.employeeName = employeeName;
        this.salary = 0;
    }
    public Employee(String employeeID, String employeeName, double salary) {
        this.employeeID = employeeID;
        this.employeeName = employeeName;
        this.salary = salary;
    }
    public void displayInformation() {
        System.out.println("Employee ID: " + this.employeeID);
        System.out.println("Employee Name: " + this.employeeName);
        System.out.println("Salary: " + this.salary);
    }
}
public class Ls4 {
    public static void main(String[] args) {
        Employee employee = new Employee();
        Employee employee1 = new Employee("employee1", "employee1");
        Employee employee2 = new Employee("employee2", "employee2",500);
        employee.displayInformation();
        employee1.displayInformation();
        employee2.displayInformation();
    }
}
