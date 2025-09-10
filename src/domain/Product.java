package domain;
import domain.defaultDomain.DefaultDomain;
import domain.defaultDomain.IDefaultDomain;

import java.util.Objects;

public class Product extends DefaultDomain implements IDefaultDomain {
    private String ean;
    private String name;

    public Product() {};

    public Product(String ean, String name) {
        this.ean = ean;
        this.name = name;
    };

    public void setEan(String ean) {
        this.ean = ean;
    }

    private String getEan() {
        return this.ean;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    @Override
    public String getCodigo() {
        return getEan();
    }

    @Override
    public Class getTypeClass() {
        return Class.class;
    }

    @Override
    public String toString() {
        return "Product{" +
                "ean='" + ean + '\'' +
                ", name='" + name + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(ean, product.ean) && Objects.equals(name, product.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ean, name);
    }
}
