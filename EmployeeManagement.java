package HCL_MiniProject2;
import java.io.*;
import java.util.*;

class Employee implements Serializable {
    int id;
    String name, dept;
    double salary;

    Employee(int id, String name, String dept, double salary) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.salary = salary;
    }

    public String toString() {
        return id + " | " + name + " | " + dept + " | " + salary;
    }
}

public class EmployeeManagement {

    static final String FILE = "emp.dat";
    static ArrayList<Employee> list = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        login();
        load();

        while (true) {
            System.out.println("\n1.Add 2.Display 3.Search 4.Update Salary 5.Delete 6.Sort 7.Departments 8.Exit");
            try {
                switch (sc.nextInt()) {
                    case 1 -> add();
                    case 2 -> list.forEach(System.out::println);
                    case 3 -> search();
                    case 4 -> update();
                    case 5 -> delete();
                    case 6 -> list.stream()
                            .sorted(Comparator.comparingDouble(e -> e.salary))
                            .forEach(System.out::println);
                    case 7 -> list.stream().map(e -> e.dept).distinct().forEach(System.out::println);
                    case 8 -> System.exit(0);
                    default -> System.out.println("Invalid Choice");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                sc.nextLine();
            }
        }
    }

    static void login() {
        sc.nextLine();
        System.out.print("Username: ");
        String u = sc.nextLine();
        System.out.print("Password: ");
        String p = sc.nextLine();
        if (!u.equals("admin") || !p.equals("admin123")) {
            System.out.println("Login Failed");
            System.exit(0);
        }
        System.out.println("Login Successful");
    }

    static void add() throws Exception {
        System.out.print("ID Name Dept Salary: ");
        int id = sc.nextInt();
        String name = sc.next();
        String dept = sc.next();
        double sal = sc.nextDouble();

        if (sal <= 0) throw new Exception("Salary must be positive");
        if (dept.isEmpty()) throw new Exception("Department required");

        for (Employee e : list)
            if (e.id == id) throw new Exception("Duplicate ID");

        list.add(new Employee(id, name, dept, sal));
        save();
        System.out.println("Employee Added");
    }

    static void search() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        list.stream().filter(e -> e.id == id)
                .findFirst().ifPresentOrElse(
                        System.out::println,
                        () -> System.out.println("Not Found"));
    }

    static void update() throws Exception {
        System.out.print("ID & New Salary: ");
        int id = sc.nextInt();
        double sal = sc.nextDouble();
        if (sal <= 0) throw new Exception("Invalid Salary");

        for (Employee e : list) {
            if (e.id == id) {
                e.salary = sal;
                save();
                System.out.println("Updated");
                return;
            }
        }
        System.out.println("Employee Not Found");
    }

    static void delete() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        if (list.removeIf(e -> e.id == id)) {
            save();
            System.out.println("Deleted");
        } else {
            System.out.println("Employee Not Found");
        }
    }

    static void save() {
        try (ObjectOutputStream o = new ObjectOutputStream(new FileOutputStream(FILE))) {
            o.writeObject(list);
        } catch (IOException e) {
            System.out.println("File Save Error");
        }
    }

    static void load() {
        try (ObjectInputStream o = new ObjectInputStream(new FileInputStream(FILE))) {
            list = (ArrayList<Employee>) o.readObject();
        } catch (Exception ignored) {}
    }
}
