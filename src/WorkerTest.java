import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class WorkerTest {
    @Test
    void testWeeklyPay_NoOT() {
        Worker w = new Worker("A","B","1","Mr.",2000,20.0);
        assertEquals(800.0, w.calculateWeeklyPay(40), 0.0001);
    }
    @Test
    void testWeeklyPay_WithOT() {
        Worker w = new Worker("A","B","1","Mr.",2000,20.0);
        assertEquals(1100.0, w.calculateWeeklyPay(50), 0.0001); // 40*20 + 10*30
    }
    @Test
    void testFormatsContainNewField() {
        Worker w = new Worker("A","B","1","Mr.",2000,20.0);
        assertTrue(w.toCSV().contains("20.0"));
        assertTrue(w.toJSON().contains("hourlyPayRate"));
        assertTrue(w.toXML().contains("<hourlyPayRate>"));
    }
}
