public class Worker extends Person {
    private double hourlyPayRate;

    public Worker(String firstName, String lastName, String ID, String title, int YOB,
                  double hourlyPayRate) {
        super(firstName, lastName, ID, title, YOB);
        this.hourlyPayRate = hourlyPayRate;
    }

    public double getHourlyPayRate() { return hourlyPayRate; }
    public void setHourlyPayRate(double hourlyPayRate) { this.hourlyPayRate = hourlyPayRate; }

    public double calculateWeeklyPay(double hoursWorked) {
        double regular = Math.min(40.0, hoursWorked);
        double overtime = Math.max(0.0, hoursWorked - 40.0);
        return regular * hourlyPayRate + overtime * hourlyPayRate * 1.5;
    }

    public void displayWeeklyPay(double hoursWorked) {
        double regular = Math.min(40.0, hoursWorked);
        double overtime = Math.max(0.0, hoursWorked - 40.0);
        double regPay = regular * hourlyPayRate;
        double otPay  = overtime * hourlyPayRate * 1.5;
        System.out.printf("%-18s | %5.1f reg @ $%.2f = $%7.2f | %4.1f OT @ $%.2f = $%7.2f | Total $%7.2f%n",
                fullName(), regular, hourlyPayRate, regPay, overtime, (hourlyPayRate*1.5), otPay, (regPay+otPay));
    }

    // Include new field in CSV/JSON/XML (simple, flat formats are fine)
    @Override public String toCSV() {
        return String.join(",", getFirstName(), getLastName(), getID(), getTitle(),
                String.valueOf(getYOB()), String.valueOf(hourlyPayRate));
    }

    @Override public String toJSON() {
        return "{ \"firstName\":\"" + getFirstName() + "\", " +
                "\"lastName\":\"" + getLastName() + "\", " +
                "\"ID\":\"" + getID() + "\", " +
                "\"title\":\"" + getTitle() + "\", " +
                "\"YOB\":" + getYOB() + ", " +
                "\"hourlyPayRate\":" + hourlyPayRate + " }";
    }

    @Override public String toXML() {
        return "<Worker>" +
                "<firstName>" + getFirstName() + "</firstName>" +
                "<lastName>"  + getLastName()  + "</lastName>"  +
                "<ID>"        + getID()        + "</ID>"        +
                "<title>"     + getTitle()     + "</title>"     +
                "<YOB>"       + getYOB()       + "</YOB>"       +
                "<hourlyPayRate>" + hourlyPayRate + "</hourlyPayRate>" +
                "</Worker>";
    }
}
