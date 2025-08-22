package service;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class ProductoTest {

    private Producto producto;

    @Before
    public void before() {
        producto = new Producto( "A113" );
    }

    @Test
    public void testGetSku() {
        String esperado = "A113";
        String obtenido = producto.getSku();
        assertEquals( esperado, obtenido );
    }

    @Test
    public void testToString() {
        String esperado = "Producto(sku=A113)";
        String obtenido = producto.toString();
        assertEquals( esperado, obtenido );
    }
}