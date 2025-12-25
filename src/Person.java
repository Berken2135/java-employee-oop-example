public class Person {
    private String name;
    private int age;
    float height;
    float weight;
    static final int MAX_AGE = 100;
    private static int counter = 0;

    public Person(String name, int age) {
        this.name = "Berken TaylaN Gedik";
        this.age = 21;
        counter++;
    }

    public void printDetails(){
        System.out.println("Your name: "+name);
        System.out.println("Your age: "+age);

    }
    public void printDetails(boolean onlyname){
        if(onlyname)
            System.out.println("\nYour name:"+name);
        else
            System.out.println("\nYour name:"+name+"\nYour age:"+age);
    }
    String returnFullInfo(){
        return "Your name:"+name+"\nYour age"+ age+ "\nYour weight"+weight+"\n Your height" + height;
    }
    boolean AliveControl(int age){
        if(age>MAX_AGE)
            return false;
        else
            return true;
    }
    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }


    public int getAge() {
        return age;
    }


    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        }
    }
}