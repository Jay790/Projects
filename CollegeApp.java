import java.util.*;

class Student {
    int eno;
    String branch, sem;
    double per;

    Student(int eno, String branch, String sem, double per) {
        this.eno = eno;
        this.branch = branch;
        this.sem = sem;
        this.per = per;
    }

    public String toString() {
        return eno+" "+branch+" "+sem+" "+per;
    }
}

class MyException extends Exception {
    MyException(String msg) { super(msg); }
}

public class CollegeApp {

    static ArrayList<Student> list = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static void login() {
        for (int i = 3; i > 0; i--) {
            System.out.print("User: ");
            String u = sc.next();
            System.out.print("Pass: ");
            String p = sc.next();
            if (u.equals("Jay") && p.equals("Jay@79")) return;
            System.out.println("Wrong! Attempts left: " + (i - 1));
        }
        System.exit(0);
    }

    static void add() {
        try {
            System.out.print("Eno: ");
            int eno = sc.nextInt();
            for (Student s : list)
                if (s.eno == eno) throw new MyException("Eno must be unique");

            System.out.print("Branch: ");
            String b = sc.next();
            System.out.print("Sem: ");
            String s = sc.next();
            System.out.print("Per: ");
            double p = sc.nextDouble();

            if (b.isEmpty() || s.isEmpty()) throw new MyException("Empty value not allowed");
            if (p <= 0) throw new MyException("Invalid percentage");

            list.add(new Student(eno, b, s, p));
            System.out.println("Added ✔");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    static void search() {
        System.out.print("Eno: ");
        int eno = sc.nextInt();
        for (Student s : list)
            if (s.eno == eno) { System.out.println(s); return; }
        System.out.println("Not Found");
    }

    static void update() {
        System.out.print("Eno: ");
        int eno = sc.nextInt();
        for (Student s : list)
            if (s.eno == eno) {
                System.out.print("New Branch: ");
                s.branch = sc.next();
                return;
            }
        System.out.println("Not Found");
    }

    static void delete() {
        System.out.print("Eno: ");
        int eno = sc.nextInt();
        list.removeIf(s -> s.eno == eno);
    }

    public static void main(String[] args) {

        login();

        while (true) {
            System.out.println("\n1.Add 2.Show 3.Search 4.Update 5.Delete 6.Exit");
            switch (sc.nextInt()) {
                case 1 -> add();
                case 2 -> list.forEach(System.out::println);
                case 3 -> search();
                case 4 -> update();
                case 5 -> delete();
                case 6 -> System.exit(0);
            }
        }
    }
}
