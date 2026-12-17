import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NamTest {
    private Nam nam;
    
    @BeforeEach
    void setUp() {
        nam = new Nam();;
    }

    @Test
    void biennamnhuan() {
        assertEquals(1, nam.Nam(2020));
    }

    @Test
    void biennamkhongnhuan() {
        assertEquals(0, nam.Nam(2021));
    }

    @Test
    void biennamnhuanchia100() {
        assertEquals(0, nam.Nam(1900));
    }

    @Test
    void biennamnhuanchia400() {
        assertEquals(1, nam.Nam(2000));
    }

    @Test
    void biennamkhonghople() {
        assertThrows(IllegalArgumentException.class, () -> nam.Nam(10000));
    }
}