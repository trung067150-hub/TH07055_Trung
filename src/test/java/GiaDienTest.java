import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
class GiaDienTest {
    private GiaDien giaDien;
    @BeforeEach
    public void setUp(){
        giaDien = new GiaDien();
    }
    //HL
    @Test void KHL_am1(){
        assertThrows(IllegalArgumentException.class, () -> giaDien.GiaDien(-1));
    }
    @Test void HL_0(){
        assertEquals(1800, giaDien.GiaDien(0));
    }
}
