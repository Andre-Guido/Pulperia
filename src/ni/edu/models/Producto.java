package ni.edu.models;

import java.util.Objects;

public class Producto {
    private String articleId;
    private String articleName;
    private double articlePrice;
    private int articleStock;

    public void reduceStock(int cantidad) {
        this.articleStock -= cantidad;
    }

    public void reStock(int cantidad) {
        this.articleStock += cantidad;
    }

    public Producto() {
    }

    public Producto(String articleId, String articleName, double articlePrice, int articleStock) {
        this.articleId = articleId;
        this.articleName = articleName;
        this.articlePrice = articlePrice;
        this.articleStock = articleStock;
    }

    public String getArticleId() {
        return articleId;
    }

    public void setArticleId(String articleId) {
        this.articleId = articleId;
    }

    public String getArticleName() {
        return articleName;
    }

    public void setArticleName(String articleName) {
        this.articleName = articleName;
    }

    public double getArticlePrice() {
        return articlePrice;
    }

    public void setArticlePrice(double articlePrice) {
        this.articlePrice = articlePrice;
    }

    public int getArticleStock() {
        return articleStock;
    }

    public void setArticleStock(int articleStock) {
        this.articleStock = articleStock;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Producto producto = (Producto) o;
        return Double.compare(articlePrice, producto.articlePrice) == 0 && articleStock == producto.articleStock && Objects.equals(articleId, producto.articleId) && Objects.equals(articleName, producto.articleName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(articleId, articleName, articlePrice, articleStock);
    }

    @Override
    public String toString() {
        return "Producto{" +
                "articleId='" + articleId + '\'' +
                ", articleName='" + articleName + '\'' +
                ", articlePrice=" + articlePrice +
                ", articleStock=" + articleStock +
                '}';
    }
}
