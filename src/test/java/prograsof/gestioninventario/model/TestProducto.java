package prograsof.gestioninventario.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TestProducto {

    @Test
    void testCreacionProducto() {
        System.out.println("\n[TEST Producto] Ejecutando testCreacionProducto...");
        Producto producto1 = new Producto("P001", "Laptop", "Gaming", 1500.0, 5);

        assert producto1.getId().equals("P001") : "Error: ID incorrecto";
        assert producto1.getNombre().equals("Laptop") : "Error: Nombre incorrecto";
        assert producto1.getDescripcion().equals("Gaming") : "Error: Descripción incorrecta";
        assert producto1.getPrecio() == 1500.0 : "Error: Precio incorrecto";
        assert producto1.getCantidadEnStock() == 5 : "Error: Cantidad en stock incorrecta";

        System.out.println("✔ Atributos iniciales correctos, se ha creado el producto exitosamente.");
    }

    @Test
    void testActualizarPrecio() {
        System.out.println("\n[TEST Producto] Ejecutando testActualizarPrecio...");
        Producto producto2 = new Producto("P002", "Teclado", "Mecánico", 70.0, 10);

        producto2.actualizarPrecio(80.0);
        assert producto2.getPrecio() == 80.0 : "Error: El precio no se actualizó correctamente";

        System.out.println("✔ Comprobación de cambio de precio exitosa.");
    }

    @Test
    void testActualizarStock() {
        System.out.println("\n[TEST Producto] Ejecutando testActualizarStock...");
        Producto producto3 = new Producto("P003", "Mouse", "Óptico", 25.0, 20);

        producto3.setCantidadEnStock(15);
        assert producto3.getCantidadEnStock() == 15 : "Error: La cantidad en stock no se actualizó correctamente";

        System.out.println("✔ Comprobación de cambio de stock exitosa.");
    }
}
