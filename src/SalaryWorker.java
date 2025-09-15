public class SalaryWorker extends Worker {
    private double annualSalary;

    public SalaryWorker(String firstName, String lastName, String ID, String title, int YOB,
                        double annualSalary) {
        // hourlyPayRate not used for salary; pass 0 to Worker
        super(firstName, lastName, ID, title, YOB, 0.0);
        this.annualSalary = annualSalary;
    }

    public double getAnnualSalary() { return annualSalary; }
    public void setAnnualSalary(double annualSalary) { this.annualSalary = annualSalary; }

    @Override
    public double calculateWeeklyPay(double hoursWorked) {
        // Hours ignored for salary workers (polymorphism requires the parameter)
        return annualSalary / 52.0;
    }

    @Override
    public void displayWeeklyPay(double hoursWorked) {
        System.out.printf("%-18s | Salary weekly = $%7.2f (%,.2f / 52)%n",
                fullName(), calculateWeeklyPay(hoursWorked), annualSalary);
    }

    @Override public String toCSV() {
        return String.join(",", getFirstName(), getLastName(), getID(), getTitle(),
                String.valueOf(getYOB()), String.valueOf(annualSalary));
    }

    @Override public String toJSON() {
        return "{ \"firstName\":\"" + getFirstName() + "\", " +
                "\"lastName\":\"" + getLastName() + "\", " +
                "\"ID\":\"" + getID() + "\", " +
                "\"title\":\"" + getTitle() + "\", " +
                "\"YOB\":" + getYOB() + ", " +
                "\"annualSalary\":" + annualSalary + " }";
    }

    @Override public String toXML() {
        return "<SalaryWorker>" +
                "<firstName>" + getFirstName() + "</firstName>" +
                "<lastName>"  + getLastName()  + "</lastName>"  +
                "<ID>"        + getID()        + "</ID>"        +
                "<title>"     + getTitle()     + "</title>"     +
                "<YOB>"       + getYOB()       + "</YOB>"       +
                "<annualSalary>" + annualSalary + "</annualSalary>" +
                "</SalaryWorker>";
    }
}
