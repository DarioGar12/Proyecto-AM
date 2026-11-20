package udh.edu.pe.proyecto_am;

import java.util.ArrayList;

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

    @Test
    public void validaLimitesYValoresNoNumericos() {
        ProductoNegocio negocio = new ProductoNegocio();

        assertNull(negocio.validar("Pan", "Abarrotes", "1000000", "100000"));
        assertNotNull(negocio.validar("Pan", "Abarrotes", "1000000.01", "1"));
        assertNotNull(negocio.validar("Pan", "Abarrotes", "NaN", "1"));
        assertNotNull(negocio.validar("Pan", "Abarrotes", "2.50", "100001"));
        assertNotNull(negocio.validar("Pan", "Abarrotes", "texto", "1"));
        assertNotNull(negocio.validar("P", "Abarrotes", "2.50", "1"));
    }

    @Test
    public void calculaResumenInventarioYEstadoDeStock() {
        ProductoNegocio negocio = new ProductoNegocio();
        ArrayList<Producto> productos = new ArrayList<>();
        productos.add(new Producto("Arroz", "Abarrotes", 4.50, 20));
        productos.add(new Producto("Cafe", "Bebidas", 6.25, 3));
        productos.add(new Producto("Leche", "Lacteos", 4.20, 0));

        assertEquals(2, negocio.contarConStock(productos));
        assertEquals(108.75, negocio.calcularValorInventario(productos), 0.001);
        assertEquals("Disponible", negocio.obtenerEstadoStock(productos.get(0)));
        assertEquals("Stock bajo", negocio.obtenerEstadoStock(productos.get(1)));
        assertEquals("Agotado", negocio.obtenerEstadoStock(productos.get(2)));
    }
}