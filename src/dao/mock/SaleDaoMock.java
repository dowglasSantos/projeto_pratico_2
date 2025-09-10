package dao.mock;

import dao.generic.IGenericDao;
import domain.Client;
import domain.Product;
import domain.Sale;

public class SaleDaoMock implements IGenericDao<Sale> {
    @Override
    public Boolean save(Sale entity) {
        return true;
    }

    @Override
    public Boolean delete(String code) {
        return true;
    }

    @Override
    public Boolean edit(String code) {
        return true;
    }

    @Override
    public Sale getEntity(String code) {
        return new Sale(new Client("undefined", "undefined"), new Product("undefined", "undefined"));
    }
}
