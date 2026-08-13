public class Main {
    public static void main(String[]args){

      // Creating three employee objects using constructor

        Employee e1 = new Employee(101, "Ammara", 45000.0);
        Employee e2 = new Employee(102, "Sarah", 50000.0);
        Employee e3 = new Employee(103, "Sana", 55000.0);

      // Updating salary of second employ using setter method
        e2.setSalary(60000.0);

      // Displaying details of all Employees
        System.out.println("Employee Details:\n");

        e1.displayInfo();
        e2.displayInfo();
        e3.displayInfo();
         
      // Printing Company Name
        System.out.println("Company Name: "+Employee.companyName);
    }
    
}
