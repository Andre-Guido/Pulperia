package ni.edu.services;

import ni.edu.models.Producto;

public class ProductoService {
    private Producto[] productos;
    private int pos = 0;

    public ProductoService() {
        this.productos = new Producto[20];
    }

    public void agregarProducto(String id, String nombre, double precio, int stock) {
        if (pos < productos.length) {
            productos[pos] = new Producto(id, nombre, precio, stock);
            pos++;
        }
    }

    public Producto buscarPorId(String id) {
        for (int i = 0; i < pos; i++) {
            if (productos[i].getArticleId().equalsIgnoreCase(id)) {
                return productos[i];
            }
        }
        return null;
    }

    public Producto[] getProductos() {
        return this.productos;
    }
}
