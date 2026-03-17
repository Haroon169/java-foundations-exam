public class Main {
    

    public static void main(String[] args) {

        System.out.println("=== PART A: Salary Utilities ===");
        System.out.println("Annual salary (3000/month): " + SalaryUtils.calculateAnnualSalary(3000));
        System.out.println("Tax on 8000: "   + SalaryUtils.calculateTax(8000));
        System.out.println("Tax on 25000: "  + SalaryUtils.calculateTax(25000));
        System.out.println("Tax on 50000: "  + SalaryUtils.calculateTax(50000));
        System.out.println("Net salary (25000): " + SalaryUtils.calculateNetSalary(25000));
        System.out.println("After 10% raise on 3000: " + SalaryUtils.applyRaise(3000, 10));


        System.out.println("\n=== PART B: Employee Manager ===");
        EmployeeManager manager = new EmployeeManager();

        Employee e1 = new Employee(1, "Ahmed", "Engineering", 3500);
        Employee e2 = new Employee(2, "Sara",  "Engineering", 4000);
        Employee e3 = new Employee(3, "Zaid",  "HR",          2800);

        manager.addEmployee(e1);
        manager.addEmployee(e2);
        manager.addEmployee(e3);

        System.out.println("Total employees: " + manager.getEmployeeCount());
        System.out.println("Find ID 2: " + manager.findById(2));
        System.out.println("Find ID 99: " + manager.findById(99));
        System.out.println("Engineering dept: " + manager.getEmployeesByDepartment("engineering"));


        System.out.println("\n=== PART C: Inheritance & Polymorphism ===");
        Manager mgr    = new Manager(4, "Sara", "Engineering", 5000, 8);
        Intern  intern = new Intern(5, "Ali",   "Marketing",   1200, "UoB");

        manager.addEmployee(mgr);
        manager.addEmployee(intern);

        for (Employee emp : manager.getAllEmployees()) {
            System.out.println(emp.getName() + " bonus: " + emp.getBonus());
        }


        System.out.println("\n=== PART D: Exception Handling ===");

        try {
            manager.removeEmployee(99);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        try {
            manager.promoteToManager(4, 5);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        try {
            Employee bad = new Employee(6, "Ghost", "Finance", -500);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }


        System.out.println("\n=== BONUS: CSV Export ===");
        String csv = manager.exportAllToCSV();
        System.out.println(csv);

    }
}
