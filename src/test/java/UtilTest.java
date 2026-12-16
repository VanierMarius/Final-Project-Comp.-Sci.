import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import util.Util;

public class UtilTest {
    @Test
    void testToTitleCase_1() {
        String str = "marius morosan";
        String expected = "Marius Morosan";
        String result = Util.toTitleCase(str);

        Assertions.assertEquals(expected, result);
    }
    @Test
    void testToTitleCase_2() {
        String str = "MAriuS moRoSaN";
        String expected = "Marius Morosan";
        String result = Util.toTitleCase(str);

        Assertions.assertEquals(expected, result);
    }
    @Test
    void testToTitleCase_3() {
        String str = "MARIUS MOROSAN";
        String expected = "Marius Morosan";
        String result = Util.toTitleCase(str);

        Assertions.assertEquals(expected, result);
    }


}
