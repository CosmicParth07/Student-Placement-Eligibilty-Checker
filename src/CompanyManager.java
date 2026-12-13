import java.util.ArrayList;

public class CompanyManager {

    private ArrayList<PlacementCriteria> companies = new ArrayList<>();

    public CompanyManager() {

        // Default companies
        companies.add(new CompanyCriteria("Company A", 7.0, 60, 60, 0));
        companies.add(new CompanyCriteria("Company B", 8.0, 70, 70, 0));
        companies.add(new CompanyCriteria("Company C", 6.5, 55, 55, 2));
    }

    public void addCompany(PlacementCriteria criteria) {
        companies.add(criteria);
    }

    public boolean exists(String name) {

        for (PlacementCriteria c : companies) {

            if (c.getCompanyName().equalsIgnoreCase(name)) {
                return true;
            }
        }

        return false;
    }

    public ArrayList<PlacementCriteria> getCompanies() {
        return companies;
    }

    public void displayAll() {

        for (PlacementCriteria c : companies) {
            c.displayCriteria();
        }
    }

    // Menu dikhao aur user se company choose karwao
    public PlacementCriteria selectCompany(InputHandler input) {

        for (int i = 0; i < companies.size(); i++) {

            System.out.println((i + 1) + ". "
                    + companies.get(i).getCompanyName());
        }

        int choice = input.readInt("Select Company: ", 1, companies.size());

        return companies.get(choice - 1);
    }
}
