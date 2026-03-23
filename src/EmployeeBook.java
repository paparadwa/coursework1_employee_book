public class EmployeeBook {
    private Employee[] employees = new Employee[10];

    public EmployeeBook(Employee[] employees) {
        this.employees = employees;
    }

    @Override
    public String toString() {
        String employeesList = "";
        if (this.employees.length != 0) {
            for (Employee employee : this.employees) {
                if (employee == null) {
                    continue;
                } else {
                    employeesList = employeesList + employee.toString() + " ";
                }
            }
            return "Список сотрудников: " + employeesList;
        } else {
            return "Список сотрудников пуст";
        }
    }

    public double countAverageSalary() {
        double total = 0;
        int employeesCounter = 0;
        for (Employee employee : this.employees) {
            if (employee == null) {
                break;
            } else {
                total += employee.getSalary();
                employeesCounter++;
            }
        }
        return total / employeesCounter;
    }

    public StringBuilder getTax(String type) {
        switch (type) {
            case "PROPORTIONAL":
                StringBuilder employeeTaxes = new StringBuilder();
                for (Employee employee : this.employees) {
                    if (employee == null) {
                        continue;
                    } else {
                        employeeTaxes.append(employee.getSurNamePatr()).append(". Налог: ").append(employee.getSalary() * 0.13).append(" || ");
                    }
                }
                return employeeTaxes;
            case "PROGRESSIVE":
                StringBuilder employeeTaxesProgressive = new StringBuilder();
                for (Employee employee : this.employees) {
                    if (employee == null) {
                        continue;
                    } else if (employee.getSalary() <= 150) {
                        employeeTaxesProgressive.append(employee.getSurNamePatr()).append(". Налог: ").append(employee.getSalary() * 0.13d).append(" || ");
                    } else if (employee.getSalary() <= 350) {
                        employeeTaxesProgressive.append(employee.getSurNamePatr()).append(". Налог: ").append(employee.getSalary() * 0.17d).append(" || ");
                    } else if (employee.getSalary() > 350) {
                        employeeTaxesProgressive.append(employee.getSurNamePatr()).append(". Налог: ").append(employee.getSalary() * 0.21d).append(" || ");
                    }
                }
                return employeeTaxesProgressive;
            default:
                return new StringBuilder("Неизвестное значение");
        }
    }

    public void raiseSalaryByDepartment(int dep, int percent) {
        for (int i = 0; i < this.employees.length; i++) {
            if (this.employees[i].getDepartment() != dep) {
                continue;
            } else {
                System.out.println("До повышения:");
                this.employees[i].printShortInfo();
                this.employees[i].setSalary(this.employees[i].getSalary() + this.employees[i].getSalary() * percent / 100);
                System.out.println("После повышения:");
                this.employees[i].printShortInfo();
            }
        }
    }

    public void employeeOfDepartmentWithHigherSalary(int dep, int salForCompare) {
        for (int i = 0; i < this.employees.length; i++) {
            if (this.employees[i].getDepartment() == dep && this.employees[i].getSalary() > salForCompare) {
                this.employees[i].printShortInfo();
            }
        }
    }

    public void employeesWithLowerSalary(int wage, int employeeNumber) {
        int employeeCounter = 0;
        while (employeeCounter != this.employees.length) {
            if (employeeNumber == 0) {
                break;
            } else {
                if (this.employees[employeeCounter].getSalary() < wage) {
                    this.employees[employeeCounter].printShortInfo();
                    employeeNumber--;
                }
                employeeCounter++;
            }
        }
    }

    public boolean isThereEmployeeBySalary(Employee employee) {
        boolean flag = false;
        for (Employee value : this.employees) {
            if (value.equals(employee)) {
                flag = true;
                break;
            }
        }
        return flag;
    }

    public boolean insertEmployee(Employee employee) {
        for (int i = 0; i < this.employees.length; i++) {
            if (this.employees[i] == null) {
                this.employees[i] = employee;
                return true;
            }
        }
        return false;
    }

    public void employeeById(int id) {
        for (Employee employee : this.employees) {
            if (employee.getId() == id) {
                employee.printShortInfo();
                break;
            }
        }
    }
}
