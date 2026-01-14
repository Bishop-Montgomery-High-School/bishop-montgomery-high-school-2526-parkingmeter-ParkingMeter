import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ParkingMeterTest {

    @Test
    public void testConstructorInitialization() {
        ParkingMeter meter = new ParkingMeter(30, 0.50);

        // Indirectly verify state through behavior
        assertEquals("Receipt 1001, cost $5.0", meter.addTime(10));
    }

    @Test
    public void testSingleValidPurchase() {
        ParkingMeter meter = new ParkingMeter(0, 1.00);

        String result = meter.addTime(5);
        assertEquals("Receipt 1001, cost $5.0", result);
    }

    @Test
    public void testMultipleValidPurchasesIncrementReceipt() {
        ParkingMeter meter = new ParkingMeter(10, 0.50);

        assertEquals("Receipt 1001, cost $5.0", meter.addTime(10));
        assertEquals("Receipt 1002, cost $2.5", meter.addTime(5));
    }

    @Test
    public void testInvalidPurchaseZeroMinutes() {
        ParkingMeter meter = new ParkingMeter(20, 0.25);

        String result = meter.addTime(0);
        assertEquals("Invalid Purchase", result);

        // Receipt number should NOT advance
        assertEquals("Receipt 1001, cost $2.5", meter.addTime(10));
    }

    @Test
    public void testInvalidPurchaseNegativeMinutes() {
        ParkingMeter meter = new ParkingMeter(20, 0.25);

        String result = meter.addTime(-5);
        assertEquals("Invalid Purchase", result);

        // Ensure state was not modified
        assertEquals("Receipt 1001, cost $2.5", meter.addTime(10));
    }
}
