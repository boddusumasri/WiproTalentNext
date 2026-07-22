public class TestEmployee {

    private String name;
    private double annualSalary;
    private int yearStarted;
    private String nationalInsuranceNumber;

    // Constructor
    public TestEmployee(String name, double annualSalary, int yearStarted,
                        String nationalInsuranceNumber) {
        this.name = name;
        this.annualSalary = annualSalary;
        this.yearStarted = yearStarted;
        this.nationalInsuranceNumber = nationalInsuranceNumber;
    }

    public String getName() {
        return name;
    }

    public double getAnnualSalary() {
        return annualSalary;
    }

    public int getYearStarted() {
        return yearStarted;
    }

    public String getNationalInsuranceNumber() {
        return nationalInsuranceNumber;
    }

    public static void main(String[] args) {

        TestEmployee emp = new TestEmployee(
                "Keerthi",
                650000,
                2025,
                "NIN12345");

        System.out.println("Employee Details");
        System.out.println("Name : " + emp.getName());
        System.out.println("Annual Salary : " + emp.getAnnualSalary());
        System.out.println("Year Started : " + emp.getYearStarted());
        System.out.println("National Insurance Number : "
                + emp.getNationalInsuranceNumber());
    }
}