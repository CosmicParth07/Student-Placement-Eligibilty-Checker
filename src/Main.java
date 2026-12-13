public class Main {

    static StudentManager manager = new StudentManager();
    static EligibilityChecker checker = new EligibilityChecker();
    static StudentSorter sorter = new StudentSorter();
    static StudentReport report = new StudentReport();
    static InputHandler input = new InputHandler();
    static CompanyManager companies = new CompanyManager();
    static FileHandler fileHandler = new FileHandler();

    public static void main(String[] args) {

        manager.loadFromDatabase();

        int choice;

        do {

            System.out.println("\n==================================");
            System.out.println(" STUDENT PLACEMENT ELIGIBILITY CHECKER");
            System.out.println("==================================");

            System.out.println("1.  Add New Student");
            System.out.println("2.  View All Students");
            System.out.println("3.  Search Student By ID");
            System.out.println("4.  Search Student By Name");
            System.out.println("5.  Update Student");
            System.out.println("6.  Delete Student");
            System.out.println("7.  Check Placement Eligibility (One Company)");
            System.out.println("8.  Check Eligibility For All Companies");
            System.out.println("9.  View Company Criteria");
            System.out.println("10. Add New Company");
            System.out.println("11. Sort Students");
            System.out.println("12. Generate Placement Report");
            System.out.println("13. Export Students To CSV");
            System.out.println("14. Import Students From CSV");
            System.out.println("15. Exit");

            choice = input.readInt("Enter your choice: ", 1, 15);

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    manager.displayAllStudents();
                    break;

                case 3:
                    searchById();
                    break;

                case 4:
                    searchByName();
                    break;

                case 5:
                    updateStudent();
                    break;

                case 6:
                    deleteStudent();
                    break;

                case 7:
                    checkOneCompany();
                    break;

                case 8:
                    checkAllCompanies();
                    break;

                case 9:
                    companies.displayAll();
                    break;

                case 10:
                    addCompany();
                    break;

                case 11:
                    sortStudents();
                    break;

                case 12:
                    generateReport();
                    break;

                case 13:
                    fileHandler.exportToCsv(manager.getStudents(), "students.csv");
                    break;

                case 14:
                    fileHandler.importFromCsv(manager, "students.csv");
                    break;

                case 15:
                    System.out.println("Thank you for using our project!");
                    break;
            }

        } while (choice != 15);
    }

    // ---------- Student Management ----------

    static void addStudent() {

        int id = input.readInt(
                "Enter Student ID: ", 1, Integer.MAX_VALUE);

        String name = input.readString("Enter Student Name: ");

        double cgpa = input.readDouble("Enter CGPA: ", 0, 10);

        double tenth = input.readDouble("Enter 10th Percentage: ", 0, 100);

        double twelfth = input.readDouble("Enter 12th Percentage: ", 0, 100);

        int backlogs = input.readInt(
                "Enter Backlogs: ", 0, Integer.MAX_VALUE);

        Student student = new Student(
                id, name, cgpa, tenth, twelfth, backlogs);

        try {

            manager.addStudent(student);

            System.out.println("Student added successfully!");

        } catch (InvalidStudentException e) {

            System.out.println(e.getMessage());
        }
    }

    static void searchById() {

        int searchId = input.readInt(
                "Enter Student ID to search: ", 1, Integer.MAX_VALUE);

        Student found = manager.searchStudent(searchId);

        if (found != null) {

            found.displayDetails();

        } else {

            System.out.println("Student not found!");
        }
    }

    static void searchByName() {

        String keyword = input.readString("Enter name to search: ");

        java.util.List<Student> result = manager.searchByName(keyword);

        if (result.isEmpty()) {

            System.out.println("No student found!");

        } else {

            manager.printList(result);
        }
    }

    static void updateStudent() {

        int id = input.readInt(
                "Enter Student ID to update: ", 1, Integer.MAX_VALUE);

        Student s = manager.searchStudent(id);

        if (s == null) {

            System.out.println("Student not found!");
            return;
        }

        System.out.println("Enter new details (ID cannot be changed):");

        // Purani values ek baar backup me rakho, error aaye to wapas kar denge
        String oldName = s.getName();
        double oldCgpa = s.getCgpa();
        double oldTenth = s.getTenthPercentage();
        double oldTwelfth = s.getTwelfthPercentage();
        int oldBacklogs = s.getBacklogs();

        s.setName(input.readString("New Name: "));
        s.setCgpa(input.readDouble("New CGPA: ", 0, 10));
        s.setTenthPercentage(input.readDouble("New 10th Percentage: ", 0, 100));
        s.setTwelfthPercentage(input.readDouble("New 12th Percentage: ", 0, 100));
        s.setBacklogs(input.readInt("New Backlogs: ", 0, Integer.MAX_VALUE));

        try {

            manager.updateStudent(s);

            System.out.println("Student updated successfully!");

        } catch (InvalidStudentException e) {

            System.out.println(e.getMessage());

            s.setName(oldName);
            s.setCgpa(oldCgpa);
            s.setTenthPercentage(oldTenth);
            s.setTwelfthPercentage(oldTwelfth);
            s.setBacklogs(oldBacklogs);
        }
    }

    static void deleteStudent() {

        int id = input.readInt(
                "Enter Student ID to delete: ", 1, Integer.MAX_VALUE);

        if (manager.deleteStudent(id)) {

            System.out.println("Student deleted successfully!");

        } else {

            System.out.println("Student not found!");
        }
    }

    // ---------- Eligibility ----------

    static void checkOneCompany() {

        int checkId = input.readInt(
                "Enter Student ID: ", 1, Integer.MAX_VALUE);

        Student selected = manager.searchStudent(checkId);

        if (selected == null) {

            System.out.println("Student not found!");
            return;
        }

        PlacementCriteria criteria = companies.selectCompany(input);

        checker.checkStudent(selected, criteria);
    }

    static void checkAllCompanies() {

        int checkId = input.readInt(
                "Enter Student ID: ", 1, Integer.MAX_VALUE);

        Student selected = manager.searchStudent(checkId);

        if (selected == null) {

            System.out.println("Student not found!");
            return;
        }

        checker.checkAllCompanies(selected, companies.getCompanies());
    }

    static void addCompany() {

        String name = input.readString("Enter Company Name: ");

        if (companies.exists(name)) {

            System.out.println("Company already exists!");
            return;
        }

        double cgpa = input.readDouble("Minimum CGPA: ", 0, 10);
        double tenth = input.readDouble("Minimum 10th %: ", 0, 100);
        double twelfth = input.readDouble("Minimum 12th %: ", 0, 100);
        int backlogs = input.readInt(
                "Maximum Backlogs: ", 0, Integer.MAX_VALUE);

        companies.addCompany(
                new CompanyCriteria(name, cgpa, tenth, twelfth, backlogs));

        System.out.println("Company added successfully!");
    }

    // ---------- Sorting & Report ----------

    static void sortStudents() {

        System.out.println("1. By CGPA (High to Low)");
        System.out.println("2. By Name (A to Z)");
        System.out.println("3. By Student ID");

        int sortChoice = input.readInt("Sort by: ", 1, 3);

        if (sortChoice == 1) {

            sorter.sortByCgpa(manager.getStudents());

        } else if (sortChoice == 2) {

            sorter.sortByName(manager.getStudents());

        } else {

            sorter.sortById(manager.getStudents());
        }

        manager.displayAllStudents();
    }

    static void generateReport() {

        if (manager.getStudents().isEmpty()) {

            System.out.println("No students available for report.");
            return;
        }

        PlacementCriteria criteria = companies.selectCompany(input);

        String text = report.buildReport(manager.getStudents(), criteria);

        System.out.println(text);

        // File me save karne ka kaam alag thread me
        Thread reportThread = new Thread(
                new BackgroundTask(text, "placement_report.txt"));

        reportThread.start();

        try {

            reportThread.join();

        } catch (InterruptedException e) {

            System.out.println("Main thread interrupted!");

            Thread.currentThread().interrupt();
        }
    }
}
