package sn.misid;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class AppTest {
    @Test
    void salue() {
        assertEquals("Bonjour Awa", App.saluer("Awa"));
    }
}
