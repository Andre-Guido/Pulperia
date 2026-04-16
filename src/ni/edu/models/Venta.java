package ni.edu.models;

import java.time.LocalDate;
import java.util.Objects;

public class Venta {
    private String billId;
    private LocalDate date;
    private String paymentMethod;
    private double total;

    public Venta() {
    }

    public Venta(String billId, LocalDate date, String paymentMethod, double total) {
        this.billId = billId;
        this.date = date;
        this.paymentMethod = paymentMethod;
        this.total = total;
    }

    public String getBillId() {
        return billId;
    }

    public void setBillId(String billId) {
        this.billId = billId;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Venta venta = (Venta) o;
        return Double.compare(total, venta.total) == 0 && Objects.equals(billId, venta.billId) && Objects.equals(date, venta.date) && Objects.equals(paymentMethod, venta.paymentMethod);
    }

    @Override
    public int hashCode() {
        return Objects.hash(billId, date, paymentMethod, total);
    }

    @Override
    public String toString() {
        return "Venta{" +
                "billId='" + billId + '\'' +
                ", date=" + date +
                ", paymentMethod='" + paymentMethod + '\'' +
                ", total=" + total +
                '}';
    }
}
