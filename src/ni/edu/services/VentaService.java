package ni.edu.services;

import ni.edu.models.DetalleVenta;
import ni.edu.models.Venta;

import java.time.LocalDate;

public class VentaService {
    private Venta[] ventas;
    private int pos = 0;

    public VentaService() {
        this.ventas = new Venta[50];
    }

    public void registrarVenta(String billId, String paymentMethod, DetalleVenta[] detalles, int cant) {
        double totalAcumulado = 0;

        for (int i = 0; i < cant; i++) {
            totalAcumulado += detalles[i].getSubTotal();
            int stockActual = detalles[i].getProduct().getArticleStock();
            detalles[i].getProduct().setArticleStock(stockActual - detalles[i].getQuantity());
        }
        ventas[pos] = new Venta(billId, LocalDate.now(), paymentMethod, totalAcumulado);
        pos++;
    }

    public Venta[] getVentas() {
        return this.ventas;
    }
}
