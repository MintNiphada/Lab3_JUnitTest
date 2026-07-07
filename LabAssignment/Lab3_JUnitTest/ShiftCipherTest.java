import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ShiftCipherTest {

    @Test
    void TS001_Uppercase() {
        ShiftCipher cipher = new ShiftCipher();
        String result = cipher.shift("SOFTWARE", 3);
        assertEquals("VRIWZDUH", result);
    }


    @Test
    void TS002_Lowercase() {
        ShiftCipher cipher = new ShiftCipher();
        String result = cipher.shift("software", 3);
        assertEquals("vriwzhuh", result);
    }


    @Test
    void TS003_Positive() {
        ShiftCipher cipher = new ShiftCipher();
        String result = cipher.shift("soft7WARE9", 3);
        assertEquals("vriw7ZDUH9", result);
    }


    @Test
    void TS004_Negative() {
        ShiftCipher cipher = new ShiftCipher();
        String result = cipher.shift("", 3);
        assertEquals("", result);
    }
}