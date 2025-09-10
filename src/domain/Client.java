package domain;
import domain.defaultDomain.DefaultDomain;
import domain.defaultDomain.IDefaultDomain;

import java.util.Objects;

public class Client extends DefaultDomain implements IDefaultDomain {
    private String cpf;
    private String name;

    public Client() {};

    public Client(String cpf, String name) {
        this.cpf = cpf;
        this.name = name;
    };

    public void setCpf(String cpf){
        this.cpf = cpf;
    }

    private String getCpf() {
        return this.cpf;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    @Override
    public String getCodigo() {
        return getCpf();
    }

    @Override
    public Class getTypeClass() {
        return Class.class;
    }

    @Override
    public String toString() {
        return "Client{" +
                "cpf='" + cpf + '\'' +
                ", name='" + name + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Client client = (Client) o;
        return Objects.equals(cpf, client.cpf) && Objects.equals(name, client.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cpf, name);
    }
}
