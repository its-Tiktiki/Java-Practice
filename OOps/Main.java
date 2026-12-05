public class Main {
    public static void main(String[] args){
        Student s1 = new Student();
        s1.printInfo();

        Teacher t1 = new Teacher("Arpa", 19, 10000);
        t1.printInfo();

        Teacher t2 = new Teacher();
        t2.printInfo();
    }
}

class Student{
    String name;
    int age;
    int roll;

    public void printInfo(){
        System.out.println("Student Information: ");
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

    Teacher(String n, int a, int s){
        name = n;
        age = a;
        salary = s;
    }

    Teacher(){

    }
    public void printInfo(){
        System.out.println("Teacher Information: ");
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
        System.out.println("Salary: "+salary);
    }
}