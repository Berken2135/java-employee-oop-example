//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Employee employee1 = new Employee("CS","Berken Taylan Gedik",124,4,true);
        employee1.EmployeeDetails();
        employee1.CalculateSalary(employee1.isMoney());
        //Person person = new Person("Berken Taylan Gedik",21);
        //person.printDetails(false);
    }
}