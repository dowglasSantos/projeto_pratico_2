package domain;
import domain.defaultDomain.DefaultDomain;
import domain.defaultDomain.IDefaultDomain;

import java.util.Objects;
import java.util.UUID;

public class Sale extends DefaultDomain implements IDefaultDomain {
    private String id;
    private Client client;
    private Product product;

    public Sale() {};

    public Sale(Client client, Product product) {
        this.id = UUID.randomUUID().toString();
        this.client = client;
        this.product = product;
    }

    private String getId() {
        return this.id;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Client getClient() {
        return client;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Product getProduct() {
        return this.product;
    }

    @Override
    public String getCodigo() {
        return getId();
    }

    @Override
    public Class getTypeClass() {
        return Class.class;
    }

    @Override
    public String toString() {
        return "Sale{" +
                "id='" + id + '\'' +
                ", client=" + client +
                ", product=" + product +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Sale sale = (Sale) o;
        return Objects.equals(id, sale.id) && Objects.equals(client, sale.client) && Objects.equals(product, sale.product);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, client, product);
    }
}
