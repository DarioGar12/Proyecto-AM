package udh.edu.pe.proyecto_am;

import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */
public class ExampleUnitTest {
    @Test
    public void nombreYCategoriaSonObligatorios() {
        ProductoNegocio negocio = new ProductoNegocio();
        assertEquals("Ingresa el nombre del producto",
                negocio.validar("", "Abarrotes", "4.50", "20"));
        assertEquals("Ingresa la categoria",
                negocio.validar("Arroz", "", "4.50", "20"));
    }

    @Test
    public void precioCantidadYSinStockSonValidados() {
        ProductoNegocio negocio = new ProductoNegocio();
        assertNotNull(negocio.validar("Arroz", "Abarrotes", "-1", "20"));
        assertNotNull(negocio.validar("Arroz", "Abarrotes", "0", "20"));
        assertNotNull(negocio.validar("Arroz", "Abarrotes", "4.50", "-1"));
        assertNull(negocio.validar("Arroz", "Abarrotes", "4,50", "0"));
        assertTrue(negocio.tieneStock(new Producto("Arroz", "Abarrotes", 4.50, 20)));
        assertFalse(negocio.tieneStock(new Producto("Arroz", "Abarrotes", 4.50, 0)));
    }
}