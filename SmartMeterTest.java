import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class SmartMeterTest {
    @Test
    void loadingTokenReopensClosedValve() {
        SmartMeter meter = new SmartMeter("M001", 100);
        meter.recordConsumption(3);
        assertFalse(meter.isValveOpen());
        meter.loadToken(500);
        assertTrue(meter.isValveOpen());
    }

    @Test
    void consumptionBeyondCreditClosesValve() {
        SmartMeter meter = new SmartMeter("M002", 100);
        boolean dispensed = meter.recordConsumption(3);
        assertTrue(dispensed);
        assertEquals(0, meter.getCreditBalance());
        assertFalse(meter.isValveOpen());
    }
}
