package org.example;

interface work{
    void performance();
}
class Employee {
    private int employeeId;
    private String name;
    private float salary;

    Employee(int employeeId,String name,float salary){
        this.employeeId =employeeId;
        this.name=name;
        this.salary=salary;
    }
    public int getEmployeeId(){
        return employeeId;
    }
    public String getName(){
        return name;
    }
    public float getSalary(){
        return salary;
    }
    public void setName(String name){
        this.name=name;
    }
    public void setSalary(float salary){
        if (salary >0){
            this.salary=salary;
        }
        else{
            System.out.println("Invalid salary");
        }
    }
    public void calculate(){
        System.out.println("Employee salary: "+salary);
    }

    void display(){
        System.out.println(getEmployeeId());
        System.out.println(getName());
        System.out.println(getSalary());
    }
}

class Manager extends Employee implements work{
    Manager(int employeeId,String name, float salary) {
        super(employeeId, name, salary);
    }
    public void performance(){
        System.out.println("Manager working");
    }
    @Override
    public void calculate() {
        System.out.println("Manager salary: "+getSalary());
    }
}
class Hr extends Employee implements work{
    Hr(int employeeId,String name,float salary){
        super(employeeId,name,salary);
    }

    @Override
    public void performance() {
        System.out.println("HR hiring a recruitment");
    }

    public void calculate(){
        System.out.println("HR salary: "+getSalary());
    }
}

public class Main{
    public static void main(String[] args){
        Employee e=new Employee(1,"Muthamizhan",100000);
        Employee m=new Manager(2,"Natarajan",150000);
        Employee h=new Hr(3,"Janaki",200000);
        e.calculate();
        e.display();
        m.calculate();
        m.display();
        h.setName("Santhiya");
        h.setSalary(250000);
        h.calculate();
        h.display();
        ((Manager) m).performance();
        ((Hr) h).performance();
    }
}