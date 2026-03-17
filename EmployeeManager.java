import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EmployeeManager {

    private List<Employee> employees = new ArrayList<>();
    private Map<Integer, Employee> employeeMap = new HashMap<>();

    public void addEmployee(Employee employee) {
        if (employeeMap.containsKey(employee.getId())) {
            throw new IllegalArgumentException("Employee with ID " + employee.getId() + " already exists.");
        }
        employees.add(employee);
        employeeMap.put(employee.getId(), employee);
    }

    public Employee findById(int id) {
        return employeeMap.get(id);
    }

    public List<Employee> getEmployeesByDepartment(String department) {
        List<Employee> result = new ArrayList<>();
        for (Employee e : employees) {
            if (e.getDepartment().equalsIgnoreCase(department)) {
                result.add(e);
            }
        }
        return result;
    }

    public List<Employee> getAllEmployees() {
        return employees;
    }

    public int getEmployeeCount() {
        return employees.size();
    }

    public String exportAllToCSV() {
        String result = "";
        for (Employee e : employees) {
            result = result + e.toCSV() + "\n";
        }
        return result;
    }

    public void removeEmployee(int id) {
        Employee employee = employeeMap.get(id);
        if (employee == null) {
            throw new IllegalArgumentException("Employee with ID " + id + " not found");
        }
        employees.remove(employee);
        employeeMap.remove(id);
    }

    public Manager promoteToManager(int id, int teamSize) {
        Employee employee = employeeMap.get(id);
        if (employee == null) {
            throw new IllegalArgumentException("Employee with ID " + id + " not found");
        }
        if (employee instanceof Manager) {
            throw new IllegalArgumentException("Employee " + id + " is already a Manager");
        }
        Manager newManager = new Manager(employee.getId(), employee.getName(),
                employee.getDepartment(), employee.getSalary(), teamSize);
        removeEmployee(id);
        addEmployee(newManager);
        return newManager;
    }
}
