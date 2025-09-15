import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SalaryWorkerTest {
    @Test
    void testWeeklyPay() {
        SalaryWorker s = new SalaryWorker("A","B","9","Ms.",1995, 104000);
        assertEquals(2000.0, s.calculateWeeklyPay(50), 0.0001); // 104000 / 52
        assertEquals(2000.0, s.calculateWeeklyPay(30), 0.0001); // hours ignored
    }
    @Test
    void testFormatsContainNewField() {
        SalaryWorker s = new SalaryWorker("A","B","9","Ms.",1995, 52000);
        assertTrue(s.toCSV().contains("52000"));
        assertTrue(s.toJSON().contains("annualSalary"));
        assertTrue(s.toXML().contains("<annualSalary>"));
    }
}
