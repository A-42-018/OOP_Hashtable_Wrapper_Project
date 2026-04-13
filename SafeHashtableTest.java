import edu.diu.F43.alif.SafeHashtable;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class SafeHashtableTest {

    @Test
    void testAllMethods() {
        SafeHashtable<Integer, String> table = new SafeHashtable<>();

        table.put(1, "A");
        assertEquals("A", table.get(1));
        assertTrue(table.containsKey(1));
        assertEquals(1, table.size());

        table.remove(1);
        assertFalse(table.containsKey(1));

        table.clear();
        assertTrue(table.isEmpty());
    }
}