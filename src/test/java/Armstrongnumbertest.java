import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
public class ArmstrongNumberTest {
    boolean isArmstrong(int n) {
        int sum = 0, temp = n;
        while (temp > 0) {
            int d = temp % 10;
            sum += d * d * d;
            temp /= 10;
        }
        return sum == n;
    }
    @Test
    public void testArmstrong() {
        assertTrue(isArmstrong(153));
        assertFalse(isArmstrong(123));
    }
}