public class Employee {
    private String name;
    private String department;
    private int id;
    private float salary;
    private int experience;
    private boolean money;
    Employee(String department,String name,int id,int experience,boolean money){
        this.name = name;
        this.id = id;
        this.experience = experience;
        this.department = department;
        this.money = money;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public float getSalary() {
        return salary;
    }
    public void setSalary(float salary) {
        this.salary = salary;
    }
    public int getExperience() {
        return experience;
    }
    public void setExperience(int experience) {
        this.experience = experience;
    }
    public boolean isMoney() {
        return money;
    }
    public void setMoney(boolean money) {
        this.money = money;
    }

    void EmployeeDetails(){
        System.out.println("****");
        System.out.println("This employer is: "+name+"\nworks on the departmant of: "+department+"\nMoney Status: "+money);
    }
    float CalculateSalary(){
        int minimumWageDolar = 10000;
        this.salary = (minimumWageDolar)*((float) experience /5);
        return this.salary;
    }
    void CalculateSalary(boolean money){
        int minimumWageDolar = 10000;
        if (money){
            this.salary = ((minimumWageDolar)*((float) experience /5))+1000;
            System.out.println(salary);}
        else
            System.out.println(salary);

    }
}
