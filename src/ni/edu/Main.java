package ni.edu;

import ni.edu.services.ProductoService;
import ni.edu.services.VentaService;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        ProductoService prodService = new ProductoService();
        VentaService vtaService = new VentaService();
        int opcion;
        String pantalla = "1. Agregar Producto. \n2. Ver Inventario. \n3. Registrar Venta. \n4. Salir.";
        String articleId, articleName, billId, paymentMethod;
        double articlePrice, total;
        int articleStock;

        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(null, pantalla + "\nIngrese una opción:"));
            switch (opcion) {
                case 1:
                    articleId = JOptionPane.showInputDialog(null, "ID: ");
                    articleName = JOptionPane.showInputDialog(null, "Nombre: ");
                    articlePrice = Double.parseDouble(JOptionPane.showInputDialog(null, "Precio: "));
                    articleStock = Integer.parseInt(JOptionPane.showInputDialog(null, "Stock: "));
                    prodService.agregarProducto(articleId, articleName, articlePrice, articleStock);
                    break;
                case 2:
                    String reg = "";
                    for (int i = 0; i < prodService.getProductos().length; i++) {
                        if (prodService.getProductos()[i] != null) {
                            reg += prodService.getProductos()[i] + "\n";
                        }
                    }
                    JOptionPane.showMessageDialog(null, reg);
                    break;
                case 3:
                    billId = JOptionPane.showInputDialog(null, "ID Factura: ");
                    paymentMethod = JOptionPane.showInputDialog(null, "Método Pago: ");
                    total = Double.parseDouble(JOptionPane.showInputDialog(null, "Total: "));
                    vtaService.registrarVenta(billId, paymentMethod, null, 0);
                    break;
                case 4:
                    JOptionPane.showMessageDialog(null, "Saliendo.");
                    System.exit(0);
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción inválida.");
            }
        } while (opcion != 4);
    }
}
