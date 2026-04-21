import java.util.*;

class Student {
    int id;
    String name;
    double cgpa;
    boolean placed;

    Student(int id, String name, double cgpa) {
        this.id = id;
        this.name = name;
        this.cgpa = cgpa;
        this.placed = false;
    }
}

class Company {
    String name;
    double minCGPA;
    int vacancies;

    Company(String name, double minCGPA, int vacancies) {
        this.name = name;
        this.minCGPA = minCGPA;
        this.vacancies = vacancies;
    }
}

class Application {
    int studentId;
    String companyName;

    Application(int studentId, String companyName) {
        this.studentId = studentId;
        this.companyName = companyName;
    }
}

public class PlacementManagementSystem {

    static ArrayList<Student> students = new ArrayList<>();
    static ArrayList<Company> companies = new ArrayList<>();
    static ArrayList<Application> applications = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== PLACEMENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Add Company");
            System.out.println("4. View Companies");
            System.out.println("5. Apply for Job");
            System.out.println("6. Shortlist Students");
            System.out.println("7. Select Candidate");
            System.out.println("8. View Placed Students");
            System.out.println("9. Exit");

            int choice = getIntInput("Enter choice: ");

            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewStudents(); break;
                case 3: addCompany(); break;
                case 4: viewCompanies(); break;
                case 5: applyJob(); break;
                case 6: shortlist(); break;
                case 7: selectCandidate(); break;
                case 8: viewPlacedStudents(); break;
                case 9: System.out.println("Exiting..."); return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    // 🔹 Safe Integer Input
    static int getIntInput(String msg) {
        while (true) {
            System.out.print(msg);
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input! Enter a number.");
            }
        }
    }

    // 🔹 Safe Double Input
    static double getDoubleInput(String msg) {
        while (true) {
            System.out.print(msg);
            try {
                return Double.parseDouble(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input! Enter a valid number.");
            }
        }
    }

    // 1. Add Student
    static void addStudent() {
        int id = getIntInput("Enter ID: ");

        for (Student s : students) {
            if (s.id == id) {
                System.out.println("ID already exists!");
                return;
            }
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        double cgpa;
        while (true) {
            cgpa = getDoubleInput("Enter CGPA (0–10): ");
            if (cgpa >= 0 && cgpa <= 10) break;
            System.out.println("Invalid CGPA! Must be between 0 and 10.");
        }

        students.add(new Student(id, name, cgpa));
        System.out.println("Student Added Successfully!");
    }

    // 2. View Students
    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        for (Student s : students) {
            System.out.println("ID: " + s.id +
                    ", Name: " + s.name +
                    ", CGPA: " + s.cgpa +
                    ", Placed: " + (s.placed ? "Yes" : "No"));
        }
    }

    // 3. Add Company
    static void addCompany() {
        System.out.print("Enter Company Name: ");
        String name = sc.nextLine();

        double cgpa = getDoubleInput("Enter Minimum CGPA: ");
        int vacancies = getIntInput("Enter Vacancies: ");

        companies.add(new Company(name, cgpa, vacancies));
        System.out.println("Company Added!");
    }

    // 4. View Companies
    static void viewCompanies() {
        for (Company c : companies) {
            System.out.println("Company: " + c.name +
                    ", Min CGPA: " + c.minCGPA +
                    ", Vacancies: " + c.vacancies);
        }
    }

    // 5. Apply for Job
    static void applyJob() {
        int sid = getIntInput("Enter Student ID: ");
        System.out.print("Enter Company Name: ");
        String cname = sc.nextLine();

        for (Application a : applications) {
            if (a.studentId == sid && a.companyName.equalsIgnoreCase(cname)) {
                System.out.println("Already applied!");
                return;
            }
        }

        applications.add(new Application(sid, cname));
        System.out.println("Application Submitted!");
    }

    // 6. Shortlist
    static void shortlist() {
        System.out.print("Enter Company Name: ");
        String cname = sc.nextLine();

        Company comp = null;
        for (Company c : companies) {
            if (c.name.equalsIgnoreCase(cname)) {
                comp = c;
                break;
            }
        }

        if (comp == null) {
            System.out.println("Company not found!");
            return;
        }

        System.out.println("Shortlisted Students:");
        for (Application a : applications) {
            if (a.companyName.equalsIgnoreCase(cname)) {
                for (Student s : students) {
                    if (s.id == a.studentId && s.cgpa >= comp.minCGPA && !s.placed) {
                        System.out.println("ID: " + s.id + ", Name: " + s.name);
                    }
                }
            }
        }
    }

    // 7. Select Candidate
    static void selectCandidate() {
        System.out.print("Enter Company Name: ");
        String cname = sc.nextLine();

        Company comp = null;
        for (Company c : companies) {
            if (c.name.equalsIgnoreCase(cname)) {
                comp = c;
                break;
            }
        }

        if (comp == null || comp.vacancies <= 0) {
            System.out.println("No vacancies or company not found!");
            return;
        }

        int sid = getIntInput("Enter Student ID: ");

        for (Student s : students) {
            if (s.id == sid && !s.placed) {
                s.placed = true;
                comp.vacancies--;
                System.out.println("Student Selected!");
                return;
            }
        }

        System.out.println("Student not eligible!");
    }

    // 8. View Placed Students
    static void viewPlacedStudents() {
        for (Student s : students) {
            if (s.placed) {
                System.out.println("ID: " + s.id + ", Name: " + s.name);
            }
        }
    }
}