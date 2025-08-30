//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private static Employee[] employees = new Employee[10];
    private static int employeeCount = 0;

    private static void addEmployee(Employee employee) {
        if (employeeCount < employees.length) {
            employees[employeeCount++] = employee;
        }
    }

    public static void printAllEmployees() {
        for (int i = 0; i < employeeCount; i++) {
            System.out.println(employees[i].toString());
        }
    }

    public static double calculateTotalSalary() {
        double total = 0;
        for (int i = 0; i < employeeCount; i++) {
            total += employees[i].getSalary();
        }
        return total;
    }

    public static Employee findEmployeeWithMinSalary() {
        if (employeeCount == 0) return null;
        Employee min = employees[0];
        for (int i = 1; i < employeeCount; i++) {
            if (employees[i].getSalary() < min.getSalary()) {
                min = employees[i];
            }
        }
        return min;
    }

    public static Employee findEmployeeWithMaxSalary() {
        if (employeeCount == 0) return null;
        Employee max = employees[0];
        for (int i = 1; i < employeeCount; i++) {
            if (employees[i].getSalary() > max.getSalary()) {
                max = employees[i];
            }
        }
        return max;
    }

    public static double calculateAverageSalary() {
        if (employeeCount == 0) return 0;
        return calculateTotalSalary() / employeeCount;
    }

    public static void printAllFullNames() {
        for (int i = 0; i < employeeCount; i++) {
            System.out.println(employees[i].getFullName());
        }
    }

    public static void main(String[] args) {

        employees[0] = new Employee("Иванов Иван Иванович", 1, 85000);
        employees[1] = new Employee("Петрова Мария Сергеевна", 2, 92000);
        employees[2] = new Employee("Сидоров Алексей Владимирович", 3, 78000);
        employees[3] = new Employee("Кузнецова Екатерина Дмитриевна", 1, 95000);
        employees[4] = new Employee("Смирнов Дмитрий Александрович", 2, 87000);
        employees[5] = new Employee("Попова Ольга Игоревна", 3, 82000);
        employees[6] = new Employee("Васильев Андрей Николаевич", 1, 91000);
        employees[7] = new Employee("Новикова Анна Павловна", 2, 88000);
        employees[8] = new Employee("Морозов Павел Викторович", 3, 79000);
        employees[9] = new Employee("Волкова Ирина Олеговна", 1, 93000);

        employeeCount = 10;

        System.out.println("=== Все сотрудники ===");
        printAllEmployees();

        System.out.println("\n=== Сумма зарплат: " + calculateTotalSalary());
        System.out.println("=== Минимальная зарплата: " + findEmployeeWithMinSalary());
        System.out.println("=== Максимальная зарплата: " + findEmployeeWithMaxSalary());
        System.out.println("=== Средняя зарплата: " + calculateAverageSalary());

        System.out.println("\n=== ФИО всех сотрудников ===");
        printAllFullNames();
    }
}