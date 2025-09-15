package prograsof.gestioninventario.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import prograsof.gestioninventario.model.Producto;
import static org.junit.jupiter.api.Assertions.*;

class TestInventario {

    private Inventario inventario;

    @BeforeEach
    void setUp() {
        inventario = new Inventario();
    }

    @Test
    void testAgregarProducto() {
        System.out.println("\n[TEST Inventario] Ejecutando testAgregarProducto...");
        Producto p = new Producto("P001", "Mouse", "Óptico", 25.0, 20);

        inventario.agregarProducto(p);
        assert inventario.listarTodosLosProductos().contains(p) : "Error: El producto no fue agregado al inventario";

        System.out.println("✔ Producto agregado correctamente al inventario.");
    }

    @Test
    void testEliminarProductoExistente() {
        System.out.println("\n[TEST Inventario] Ejecutando testEliminarProductoExistente...");
        Producto p = new Producto("P002", "Monitor", "24 pulgadas", 200.0, 5);

        inventario.agregarProducto(p);
        boolean eliminado = inventario.eliminarProducto("P002");

        assert eliminado : "Error: El método debería haber retornado true al eliminar un producto existente";
        assert !inventario.listarTodosLosProductos().contains(p) : "Error: El producto sigue en el inventario después de eliminarse";

        System.out.println("✔ Producto existente eliminado correctamente del inventario.");
    }

    @Test
    void testEliminarProductoInexistente() {
        System.out.println("\n[TEST Inventario] Ejecutando testEliminarProductoInexistente...");
        boolean eliminado = inventario.eliminarProducto("NO_EXISTE");

        assert !eliminado : "Error: El método debería haber retornado false al intentar eliminar un producto inexistente";

        System.out.println("✔ Intento de eliminar producto inexistente manejado correctamente.");
    }
}
