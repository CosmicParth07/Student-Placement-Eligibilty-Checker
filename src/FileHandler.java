import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

// CSV file read/write. try-with-resources se file apne aap close hoti hai
public class FileHandler {

    public void exportToCsv(List<Student> students, String fileName) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {

            bw.write("id,name,cgpa,tenth,twelfth,backlogs");
            bw.newLine();

            for (Student s : students) {

                bw.write(s.toCsv());
                bw.newLine();
            }

            System.out.println(students.size()
                    + " students exported to " + fileName);

        } catch (IOException e) {

            System.out.println("Could not write file: " + e.getMessage());
        }
    }

    public void importFromCsv(StudentManager manager, String fileName) {

        int added = 0;
        int skipped = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {

            String line = br.readLine(); // pehli line header hai, skip

            while ((line = br.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                try {

                    String[] p = line.split(",");

                    Student s = new Student(
                            Integer.parseInt(p[0].trim()),
                            p[1].trim(),
                            Double.parseDouble(p[2].trim()),
                            Double.parseDouble(p[3].trim()),
                            Double.parseDouble(p[4].trim()),
                            Integer.parseInt(p[5].trim()));

                    manager.addStudent(s);

                    added++;

                } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {

                    // multi-catch: galat format wali line
                    System.out.println("Skipped bad line: " + line);
                    skipped++;

                } catch (InvalidStudentException e) {

                    System.out.println("Skipped (" + e.getMessage() + "): " + line);
                    skipped++;
                }
            }

            System.out.println("Import done. Added: " + added
                    + ", Skipped: " + skipped);

        } catch (IOException e) {

            System.out.println("Could not read file: " + e.getMessage());
        }
    }
}
