package ni.edu.models;

import java.util.Objects;

public class DetalleVenta {
    private Producto product;
    private int quantity;
    private double subTotal;

    public void calculateSubTotal() {
        if (this.product != null) {
            this.subTotal = this.product.getArticlePrice() * this.quantity;
        }
    }

    public DetalleVenta() {
    }

    public DetalleVenta(Producto product, int quantity, double subTotal) {
        this.product = product;
        this.quantity = quantity;
        this.subTotal = subTotal;
    }

    public Producto getProduct() {
        return product;
    }

    public void setProduct(Producto product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(double subTotal) {
        this.subTotal = subTotal;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        DetalleVenta that = (DetalleVenta) o;
        return quantity == that.quantity && Double.compare(subTotal, that.subTotal) == 0 && Objects.equals(product, that.product);
    }

    @Override
    public int hashCode() {
        return Objects.hash(product, quantity, subTotal);
    }

    @Override
    public String toString() {
        return "DetalleVenta{" +
                "product=" + product +
                ", quantity=" + quantity +
                ", subTotal=" + subTotal +
                '}';
    }
}
