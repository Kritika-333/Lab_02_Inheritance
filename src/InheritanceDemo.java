import java.util.ArrayList;

public class InheritanceDemo {
    public static void main(String[] args) {
        ArrayList<Worker> staff = new ArrayList<>();

        // 3 hourly workers
        staff.add(new Worker("Alex", "Rivera", "W101", "Mr.", 1999, 22.50));
        staff.add(new Worker("Priya", "Patel", "W102", "Ms.", 2001, 19.25));
        staff.add(new Worker("Jordan", "Lee",  "W103", "Mx.", 1998, 25.00));

        // 3 salary workers
        staff.add(new SalaryWorker("Sam",   "Nguyen", "S201", "Mr.", 1995, 78000));
        staff.add(new SalaryWorker("Mina",  "Ali",    "S202", "Ms.", 1992, 65000));
        staff.add(new SalaryWorker("Chris", "Kim",    "S203", "Dr.", 1988, 120000));

        double[] weeks = {40, 50, 40};

        for (int i = 0; i < weeks.length; i++) {
            double hrs = weeks[i];
            System.out.println("\n================== Week " + (i+1) + " (" + hrs + " hrs) ==================");
            System.out.printf("%-18s | %-58s | %-10s%n", "Name", "Detail", "Summary");
            System.out.println("-------------------------------------------------------------------------------------------");
            for (Worker w : staff) {
                // Detailed line (polymorphic)
                w.displayWeeklyPay(hrs);
                // Summary line (tabular)
                double pay = w.calculateWeeklyPay(hrs);
                System.out.printf("%-18s | %-58s | $%9.2f%n", w.fullName(), "", pay);
            }
        }
    }
}
