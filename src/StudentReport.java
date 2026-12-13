import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StudentReport {

    // Report ko String me banata hai (print / file dono ke liye)
    public String buildReport(ArrayList<Student> students,
                              PlacementCriteria criteria) {

        StringBuilder report = new StringBuilder();

        report.append("\n===== PLACEMENT REPORT =====\n");
        report.append("Company: ").append(criteria.getCompanyName()).append("\n\n");

        for (int i = 0; i < students.size(); i++) {

            Student student = students.get(i);

            if (criteria.checkEligibility(student)) {

                report.append(student.getName())
                        .append(" - ELIGIBLE\n");

            } else {

                report.append(student.getName())
                        .append(" - NOT ELIGIBLE\n");
            }
        }

        // Stream API se statistics
        List<Student> eligibleList = students.stream()
                .filter(s -> criteria.checkEligibility(s))
                .collect(Collectors.toList());

        int eligible = eligibleList.size();
        int notEligible = students.size() - eligible;

        report.append("\nTotal Students: ").append(students.size());
        report.append("\nEligible Students: ").append(eligible);
        report.append("\nNot Eligible Students: ").append(notEligible);

        if (!students.isEmpty()) {

            double avg = students.stream()
                    .mapToDouble(Student::getCgpa)
                    .average()
                    .orElse(0);

            report.append(String.format("\nAverage CGPA: %.2f", avg));

            Student topper = students.stream()
                    .max((a, b) -> Double.compare(a.getCgpa(), b.getCgpa()))
                    .get();

            report.append("\nTopper: ").append(topper.getName())
                    .append(" (CGPA ").append(topper.getCgpa()).append(")");
        }

        if (eligible > 0) {

            String names = eligibleList.stream()
                    .sorted((a, b) -> Double.compare(b.getCgpa(), a.getCgpa()))
                    .map(Student::getName)
                    .collect(Collectors.joining(", "));

            report.append("\nEligible (CGPA order): ").append(names);
        }

        report.append("\n");

        return report.toString();
    }
}
