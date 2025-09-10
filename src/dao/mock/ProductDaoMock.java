package dao.mock;

import dao.generic.IGenericDao;
import domain.Product;

public class ProductDaoMock implements IGenericDao<Product> {
    @Override
    public Boolean save(Product entity) {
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
    public Product getEntity(String code) {
        return new Product("undefined", "undefined");
    }
}
