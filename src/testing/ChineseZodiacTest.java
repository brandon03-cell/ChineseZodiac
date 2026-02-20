package testing;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ChineseZodiacTest {

    @Test
    void verificarAñoBase1984() {
        assertEquals("madera rata", ChineseZodiac.obtenerSigno(1984));
    }

    @Test
    void verificarQueElementoSeRepiteDosAños() {
        assertEquals("madera rata", ChineseZodiac.obtenerSigno(1984));
        assertEquals("madera buey", ChineseZodiac.obtenerSigno(1985));
    }

    @Test
    void verificarCambioDeElemento() {
        assertEquals("fuego tigre", ChineseZodiac.obtenerSigno(1986));
    }

    @Test
    void verificarAñoActual2024() {
        assertEquals("madera dragón", ChineseZodiac.obtenerSigno(2024));
    }
}