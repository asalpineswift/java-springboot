package org.alpine._assist.model;

import java.util.ArrayList;
import java.util.List;

public record Employee(String id, String email, String name, long salary, String department) {
    public static class EmployeeGenerator {

        public static List<Employee> getEmployeeDetails(){
            List<Employee> employees = new ArrayList<>();
            employees.add(new Employee("1246", "akhil_sek@email.com", "Akhil", 10000000, "Customer Support") );
            employees.add(new Employee("2246", "prith@email.com", "Prith", 12000000, "Customer Support") );
            employees.add(new Employee("32646", "sank@email.com", "Sank", 11000000, "Customer Care") );
            employees.add(new Employee("45246", "vish@email.com", "vish", 12000000, "Customer Care") );
            employees.add(new Employee("52452", "swit@email.com", "swit", 13000000, "Tech Support") );
            employees.add(new Employee("6243", "veet@email.com", "Veet", 14000000, "Tech Support") );
            employees.add(new Employee("8234", "neet@email.com", "Neet", 12000000, "Software Support") );
            employees.add(new Employee("9324", "insd@email.com", "insd", 13000000, "Software Support") );
            employees.add(new Employee("1032", "weild@email.com", "weild", 11000000, "Software Support") );
            employees.add(new Employee("8213", "won@email.com", "won", 10000000, "Software Support") );
            employees.add(new Employee("81231", "brin@email.com", "brin", 11000000, "Software Support") );
            employees.add(new Employee("93243", "Akhil_mma@email.com", "Akhil", 10000000, "Customer Support") );
            return employees;
        }
    }
}
