public class Main {
    public static void separate(){
        System.out.println("--------------------------------");
    }
    public static void main(String[] args) {
        Employee employee1 = new Employee("Иванов Иван Иванович", 2, 250);
        Employee employee2 = new Employee("Петров Пётр Петрович", 3, 350);
        Employee employee3 = new Employee("Сидоров Сидор Сидорович", 4, 450);
        System.out.println("employee1 = " + employee1);
        employee1.printShortInfo();
        System.out.println("employee2 = " + employee2);
        employee2.printShortInfo();
        System.out.println("employee3 = " + employee3);
        employee3.printShortInfo();
        separate();
        Employee employee4 = new Employee("Петров Иван Сидорович", 1, 400);
        Employee employee5 = new Employee("Иванов Сидор Петрович", 5, 100);
        Employee employee6 = new Employee("Иванов Пётр Иванович", 3, 200);
        Employee employee7 = new Employee("Шматко Олег Николаевич", 3, 450);
        Employee employee8 = new Employee("Бородин Павел Терентьевич", 5, 250);
        Employee employee9 = new Employee("Петров Сидор Иванович", 5, 350);
        Employee employee10 = new Employee("Смирнов Иван Анатольевич", 1, 500);
        //лишний работник
        Employee employee11 = new Employee("Петров Анатолий Иванович", 2, 280);
        EmployeeBook employeeBook = new EmployeeBook(new Employee[10]);
        System.out.println("employeeBook.insertEmployee(employee1) = " + employeeBook.insertEmployee(employee1));
        System.out.println("employeeBook.insertEmployee(employee2) = " + employeeBook.insertEmployee(employee2));
        System.out.println("employeeBook.insertEmployee(employee3) = " + employeeBook.insertEmployee(employee3));
        System.out.println("employeeBook.insertEmployee(employee4) = " + employeeBook.insertEmployee(employee4));
        System.out.println("employeeBook.insertEmployee(employee5) = " + employeeBook.insertEmployee(employee5));
        System.out.println("employeeBook.insertEmployee(employee6) = " + employeeBook.insertEmployee(employee6));
        System.out.println("employeeBook.insertEmployee(employee7) = " + employeeBook.insertEmployee(employee7));
        System.out.println("employeeBook.insertEmployee(employee8) = " + employeeBook.insertEmployee(employee8));
        System.out.println("employeeBook.insertEmployee(employee9) = " + employeeBook.insertEmployee(employee9));
        System.out.println("employeeBook.insertEmployee(employee10) = " + employeeBook.insertEmployee(employee10));
        System.out.println("employeeBook.insertEmployee(employee11) = " + employeeBook.insertEmployee(employee11));
        separate();
        System.out.println(employeeBook);
        separate();
        System.out.println(employeeBook.countAverageSalary());
        separate();
        System.out.println(employeeBook.getTax("PROGRESSIVE"));
        System.out.println(employeeBook.getTax("PROPORTIONAL"));
        separate();
        System.out.println(employeeBook.isThereEmployeeBySalary(employee1));
        separate();
        System.out.println(employeeBook.isThereEmployeeBySalary(employee11));
        separate();
        employeeBook.employeeById(2);
        employeeBook.employeeById(3);
        separate();
        employeeBook.raiseSalaryByDepartment(2, 2);
        separate();
        employeeBook.employeeOfDepartmentWithHigherSalary(2, 100);
        separate();
        employeeBook.employeesWithLowerSalary(300, 2);
    }
}