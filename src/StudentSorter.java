import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class StudentSorter {

    // CGPA ke hisaab se (high to low) - purana method
    public void sortByCgpa(ArrayList<Student> students) {

        Collections.sort(students,
                new Comparator<Student>() {

                    @Override
                    public int compare(Student s1, Student s2) {

                        return Double.compare(
                                s2.getCgpa(),
                                s1.getCgpa()
                        );
                    }
                }
        );

        System.out.println("Students sorted by CGPA!");
    }

    // Name ke hisaab se (A to Z) - lambda use kiya hai
    public void sortByName(ArrayList<Student> students) {

        Collections.sort(students,
                (s1, s2) -> s1.getName().compareToIgnoreCase(s2.getName()));

        System.out.println("Students sorted by Name!");
    }

    // ID ke hisaab se - Comparable (compareTo) use hota hai
    public void sortById(ArrayList<Student> students) {

        Collections.sort(students);

        System.out.println("Students sorted by ID!");
    }
}
