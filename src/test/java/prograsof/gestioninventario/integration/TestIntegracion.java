package prograsof.gestioninventario.integration;


import prograsof.gestioninventario.model.Producto;
import prograsof.gestioninventario.service.Inventario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collection;

public class TestIntegracion {

    private Inventario inventario;

    @BeforeEach
    void setUp() {
        inventario = new Inventario();
    }

    @Test
    void testAgregarYBuscarProducto() {
        System.out.println("\n[INTEGRACIÓN] Ejecutando testAgregarYBuscarProducto...");

        Producto producto = new Producto("P005", "Monitor Curvo", "27 pulgadas", 299.99, 5);

        // Paso 1: Agregar al inventario
        inventario.agregarProducto(producto);

        // Paso 2: Buscarlo por nombre
        Collection<Producto> resultados = inventario.buscarProductosPorNombre("Monitor");

        // Validaciones
        assert resultados.contains(producto) : "Error: el producto no fue encontrado tras ser agregado";

        System.out.println("✔ Producto creado, agregado y encontrado exitosamente en el inventario.");
    }

    @Test
    void testEliminarYVerificarInventario() {
        System.out.println("\n[INTEGRACIÓN] Ejecutando testEliminarYVerificarInventario...");

        Producto producto = new Producto("P006", "Teclado Mecánico", "Switches rojos", 89.99, 10);
        inventario.agregarProducto(producto);

        // Paso 1: Confirmar que está en el inventario
        assert inventario.listarTodosLosProductos().contains(producto) : "Error: el producto no se agregó correctamente";

        // Paso 2: Eliminarlo
        boolean eliminado = inventario.eliminarProducto("P006");
        assert eliminado : "Error: el método eliminarProducto debería devolver true";

        // Paso 3: Confirmar que ya no está
        assert !inventario.listarTodosLosProductos().contains(producto) : "Error: el producto sigue en el inventario después de eliminarlo";

        System.out.println("✔ Producto eliminado correctamente y verificado fuera del inventario.");
    }
}
