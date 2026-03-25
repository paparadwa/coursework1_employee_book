public class Employee {
    private String surNamePatr;
    private int department;
    private int salary;
    private static int idCounter;
    private int id;

    public Employee(String surNamePatr, int department, int salary) {
        idCounter++;
        this.surNamePatr = surNamePatr;
        this.department = department;
        this.salary = salary;
        this.id = idCounter;
    }

    public String getSurNamePatr() {
        return this.surNamePatr;
    }

    public int getId() {
        return this.id;
    }

    public int getDepartment() {
        return this.department;
    }

    public int getSalary() {
        return this.salary;
    }

    public void setDepartment(int department) {
        this.department = department;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null && getClass() != o.getClass()) {
            return false;
        }
        Employee employee = (Employee) o;
        return salary == employee.salary;
    }

    @Override
    public String toString() {
        return "Ф. И. О.: " + this.surNamePatr + ", отдел: " + this.department + ", зарплата: " + this.salary + ", ID: " + this.id;
    }

    public void printShortInfo() {
        System.out.println("Ф. И. О.: " + this.surNamePatr + ", зарплата: " + this.salary);
    }
}
