package java_8_problems;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class GroupingByExamplesMap {

    public static void main(String... args) {

        List<Stock> stocks = new ArrayList<>();

        stocks.add(new Stock("JP Morgan", 10));
        stocks.add(new Stock("VICI", 10));
        stocks.add(new Stock("HDFC", 10));
        stocks.add(new Stock("VICI", 10));
        stocks.add(new Stock("JP Morgan", 10));
        stocks.add(new Stock("JP Morgan", 10));

        // group by - stock name + sum(quality)

        Map<String, Integer> noOfStocksByName = stocks.stream().collect(Collectors.groupingBy(Stock::getName,Collectors.summingInt(Stock::getQuantity)));
        System.out.println(noOfStocksByName);


        List<Employee> employeesList = new ArrayList<>();

        // Group by Department and in that group the gender and count of that gender

        employeesList.add(new Employee(101, "Glady", "Manager", "Male", 25_00_000,30));
        employeesList.add(new Employee(102, "Vlad", "Software Engineer", "Female", 15_00_000,40));
        employeesList.add(new Employee(103, "Shine", "Lead Engineer", "Female", 20_00_000,49));
        employeesList.add(new Employee(104, "Nike", "Manager", "Female", 25_00_000,32));
        employeesList.add(new Employee(105, "Slogan", "Software Engineer", "Male", 15_00_000,49));
        employeesList.add(new Employee(106, "Eureka", "Software Engineer", "Male", 15_00_000,40));
        employeesList.add(new Employee(107, "Gag", "Software Engineer", "Male", 15_00_000,24));

        employeesList.stream()
                .collect(Collectors
                        .groupingBy(Employee::getDesignation, Collectors
                        .groupingBy(Employee::getGender, Collectors.counting())))
                .forEach((key, value) ->
                        System.out.println(key + " " + value));


        Map<String, List<Employee>> map = employeesList.stream().collect(Collectors.groupingBy(Employee::getDesignation));
        System.out.println("Designation to Employee List");
        map.forEach((k,v) -> {
            System.out.println(k + " " + v.size());
        });

        System.out.println((long) employeesList.size());

        System.out.println("Max Yearly Salary : " + employeesList.stream().mapToDouble(Employee::getSalary).max().getAsDouble());

        System.out.println("======= MAX AGE ===========");
        int maxAge = employeesList.stream().mapToInt(Employee::getAge).max().getAsInt();
        System.out.println(maxAge);


        System.out.println("======= AGE BASED COUNT OF EMPLOYEE ======");
        Map<Integer, Long> ageCountMap = employeesList.stream().collect(Collectors.groupingBy(Employee::getAge,Collectors.counting()));
        System.out.println(ageCountMap);


        List<Employee> employees = List.of(
                new Employee("Alice",   "IT",      90000, 32),
                new Employee("Bob",     "HR",      45000, 28),
                new Employee("Charlie", "IT",      55000, 35),
                new Employee("David",   "IT",      48000, 29),
                new Employee("Eve",     "Finance", 7000, 40),
                new Employee("Frank",   "IT",      120000, 45)
        );

        /*
            Given a list of employees, find all employees from "IT" department
                whose salary > 50000, sorted by salary descending, return their names.
         */

        List<String> names = employees.stream().filter(emp -> emp.getDept().equals("IT"))
                .filter(emp -> emp.getSalary() > 50000)
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .map(Employee::getName)
                .toList();

        System.out.println("Names with highest salary");
        System.out.println(names);

        /*
             a) findAny under 30
         */

        Optional<Employee> youngEmp = employees.stream().filter(e -> e.getAge() < 30).findFirst();
        youngEmp.ifPresent(e ->  System.out.println("Young Employees : " + e.getName()));

        /*
            c) Count Finance or HR
         */

        long count = employees.stream().filter(emp -> emp.getDept().equals("Finance") || emp.getDept().equals("HR")).count();
        System.out.println(count);


        /*
            Given a list of departments, each with a list of employee names,
            get a single flat list of all unique employee names, sorted A→Z.
         */

        List<List<String>> departments = List.of(
                List.of("Alice", "Bob", "Charlie"),
                List.of("Bob", "David", "Eve"),       // Bob is duplicate
                List.of("Frank", "Alice", "Grace")    // Alice is duplicate
        );

        List<String> allUnique = departments.stream().flatMap(List::stream)
                .distinct()
                .sorted()
                .toList();

        System.out.println(allUnique);

        double totalItSalary = employees.stream()
                .filter(e -> e.getDept().equals("IT"))
                .mapToDouble(Employee::getSalary)
                .reduce(0.0, Double::sum);
        System.out.println(totalItSalary);

        Map<String, Double> deptSalary = employees.stream().collect(Collectors.groupingBy(Employee::getDept, Collectors.summingDouble(Employee::getSalary)));
        System.out.println(deptSalary);

        /*
        Group employees by department.
        Then count employees per department.
        Then find highest paid employee per department.
         */

        Map<String,List<Employee>> byDept = employees.stream().collect(Collectors.groupingBy(Employee::getDept));
        System.out.println(byDept);



        /*
            b) Count per department → Map<String, Long>
         */

        Map<String, Long> countByDept = employees.stream().collect(Collectors.groupingBy(Employee::getDept, Collectors.counting()));
        System.out.println(countByDept);

        /*
            c) Average salary per department → Map<String, Double>
         */

        Map<String, Double> avgSalaryByDept = employees.stream().collect(Collectors.groupingBy(Employee::getDept, Collectors.averagingDouble(Employee::getSalary)));
        System.out.println(avgSalaryByDept);

        /*
            d) Highest paid per department → Map<String, Optional<Employee>>
         */

        Map<String, Optional<Employee>> highestPaidByDept = employees.stream().collect(Collectors.groupingBy(Employee::getDept, Collectors.maxBy(Comparator.comparing(Employee::getSalary))));
        System.out.println(highestPaidByDept);


        // Custom functional Interfaces

        Validate<Employee> salaryCheck = e -> e.getSalary() > 30000;
        Validate<Employee> ageCheck = e -> e.getAge() > 30;
        Validate<Employee> combined = ageCheck.and(salaryCheck);

        List<Employee> customvalidationList = employees.stream().filter(combined::validate).toList();
        System.out.println(customvalidationList);


        boolean allMatch = employees.stream().allMatch(e -> e.getSalary() > 40000);
        System.out.println(allMatch);

        Map<String,String> toMap = employees.stream().collect(Collectors.toMap(Employee::getName, Employee::getDept));
        System.out.println(toMap);

        List<String> top3 = employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).limit(3).map(Employee::getName).toList();
        System.out.println(top3);

        Map<String, Optional<Employee>> topByDept = employees.stream().collect(Collectors.groupingBy(Employee::getDept, Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))));
        System.out.println(topByDept);

    }

    static class Stock{
        private String name;
        private int quantity;
        private double price;

        public Stock(String name, int quantity) {
            this.name = name;
            this.quantity = quantity;
        }

        public Stock(String name, int quantity, double price) {
            super();
            this.name = name;
            this.quantity = quantity;
            this.price = price;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }
    }
}

class Employee{
    private int id;
    private String name;
    private String designation;
    private String gender;
    private double salary;
    private int age;
    private String dept;

    public Employee(int id, String name, String designation, String gender, long salary,int age) {
        this.id = id;
        this.name = name;
        this.designation = designation;
        this.gender = gender;
        this.salary = salary;
        this.age = age;
    }

    public Employee(String name, String dept, double salary, int age){
        this.name = name;
        this.dept = dept;
        this.salary = salary;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(long salary) {
        this.salary = salary;
    }

    public int getAge() {
        return age;
    }

    public String getDept() {
        return dept;
    }

    @Override
    public String toString() {
        return "Employee [id=" + id + ", name=" + name + ", designation=" + designation + ", gender=" + gender
                + ", salary=" + salary + "]";
    }

}

@FunctionalInterface
interface Validate<T>{
    boolean validate(T t);

    default Validate<T> and(Validate<T> other){
        return t -> this.validate(t) && other.validate(t);
    }
    default Validate<T> or(Validate<T> other) {
        return t -> this.validate(t) || other.validate(t);
    }
}