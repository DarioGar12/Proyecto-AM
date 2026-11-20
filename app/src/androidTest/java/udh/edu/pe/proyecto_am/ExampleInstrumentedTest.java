package udh.edu.pe.proyecto_am;

import android.content.Context;

import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.*;

/**
 * Instrumented test, which will execute on an Android device.
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */
@RunWith(AndroidJUnit4.class)
public class ExampleInstrumentedTest {
    @Test
    public void useAppContext() {
        // Context of the app under test.
        Context appContext = InstrumentationRegistry.getInstrumentation().getTargetContext();
        assertEquals("udh.edu.pe.proyecto_am", appContext.getPackageName());
    }

    @Test
    public void productosCompletanCrudYPersistenEnSQLite() {
        Context appContext = InstrumentationRegistry.getInstrumentation().getTargetContext();
        ProductosRepository repository = new ProductosRepository(appContext);
        Producto producto = new Producto("Producto de prueba", "Pruebas", 3.5, 8);
        long id = repository.crear(producto);
        assertTrue(id > 0);

        try {
            Producto guardado = new ProductosRepository(appContext).buscarPorId(id);
            assertNotNull(guardado);
            assertEquals("Producto de prueba", guardado.getNombre());
            assertEquals("Pruebas", guardado.getCategoria());
            assertEquals(3.5, guardado.getPrecio(), 0.001);
            assertEquals(8, guardado.getCantidad());

            Producto actualizado = new Producto(id, "Producto actualizado", "Pruebas", 4.25, 5);
            assertTrue(new ProductosRepository(appContext).actualizar(actualizado));

            Producto consultado = new ProductosRepository(appContext).buscarPorId(id);
            assertNotNull(consultado);
            assertEquals("Producto actualizado", consultado.getNombre());
            assertEquals(4.25, consultado.getPrecio(), 0.001);
            assertEquals(5, consultado.getCantidad());

            assertTrue(new ProductosRepository(appContext).eliminar(id));
            assertNull(new ProductosRepository(appContext).buscarPorId(id));
        } finally {
            new ProductosRepository(appContext).eliminar(id);
        }
    }
}