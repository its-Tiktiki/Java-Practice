public class Main {
    public static void main(String[] args){
        Student s1 = new Student();
        s1.printInfo();

        Teacher t1 = new Teacher("Arpa", 19, 10000);
        t1.printInfo();
    }
}

class Student{
    String name;
    int age;
    int roll;

    public void printInfo(){
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
        System.out.println("Roll: "+roll);
    }

    // constructor
    Student(){
        name = "Arpa";
        age = 19;
        roll = 7;
        System.out.println("Constructor called");
    }
}

class Teacher{
    String name;
    int age;
    int salary;
    Teacher(String name, int age, int salary){
        this.name = name;
        this.age = age;
        this.salary = salary;
    }
    public void printInfo(){
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
        System.out.println("Salary: "+salary);
    }
}