
public class EligibilityChecker {

    public boolean checkStudent(Student student,
                                PlacementCriteria criteria) {

        boolean result = criteria.checkEligibility(student);

        System.out.println("\n===== ELIGIBILITY RESULT =====");

        System.out.println("Student: " + student.getName());

        if (result) {

            System.out.println("Status: ELIGIBLE");

        } else {

            System.out.println("Status: NOT ELIGIBLE");
        }

        return result;
    }

    // Ek student ko saari companies ke against check karo (polymorphism:
    // list me PlacementCriteria hai, actual object CompanyCriteria ka hota hai)
    public void checkAllCompanies(Student student,
                                  java.util.List<PlacementCriteria> companies) {

        System.out.println("\n===== ELIGIBILITY FOR ALL COMPANIES =====");

        System.out.println("Student: " + student.getName());

        for (PlacementCriteria criteria : companies) {

            String status = criteria.checkEligibility(student)
                    ? "ELIGIBLE" : "NOT ELIGIBLE";

            System.out.println(criteria.getCompanyName() + " : " + status);
        }
    }
}
