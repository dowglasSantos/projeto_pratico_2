package dao;

import dao.generic.IGenericDao;
import domain.Sale;

public class SaleDao implements IGenericDao<Sale> {
    @Override
    public Boolean save(Sale entity) {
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
    public Sale getEntity(String code) {
        return null;
    }
}
