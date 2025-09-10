package dao;

import dao.generic.IGenericDao;
import domain.Product;

public class ProductDao implements IGenericDao<Product> {
    @Override
    public Boolean save(Product entity) {
        return false;
    }

    @Override
    public Boolean delete(String code) {
        return false;
    }

    @Override
    public Boolean edit(String code) {
        return false;
    }

    @Override
    public Product getEntity(String code) {
        return null;
    }
}
