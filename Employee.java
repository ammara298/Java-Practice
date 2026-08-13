public class Employee{

    // private data members
    private int employID;
    private String name;
    private double salary;

    // static data member
    public static String companyName = "TechNova Solutions";

    // parameterized constructor
    public Employee(int employID, String name, double salary){

        this.employID = employID;
        this.name = name;
        this.salary = salary;

    }

    // getter and setter method
    public double getSalary(){
        return salary;
    }

    public void setSalary(double salary)
    {
        this.salary = salary;
    }
    
    // public method to print Details
    public void displayInfo(){
        
        System.out.println("Employee ID : "+employID);
        System.out.println("Employee Name : "+name);
        System.out.println("Employee Salary : "+salary);

        
    }
}