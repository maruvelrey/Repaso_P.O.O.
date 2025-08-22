package service;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class InventarioTest {

    private Inventario inventario;
    private Producto producto;

    @Before
    public void before() throws Exception {
        inventario = new Inventario();
        producto = new Producto("FS4344");
        inventario.addProduct( producto );
    }

    @Test
    public void testAddProducto() {
        Producto esperado = producto;
        Producto obtenido = inventario.getProductos().get(0);
        assertEquals( esperado, obtenido );
    }

    @Test
    public void testToStringInventario() {
        String esperado = "Inventario(productos=[" + producto.toString() + "])";
        String obtenido = inventario.toString();
        assertEquals( esperado, obtenido );
    }
}