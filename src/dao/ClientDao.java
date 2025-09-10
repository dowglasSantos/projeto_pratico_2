package dao;

import dao.generic.IGenericDao;
import domain.Client;
public class ClientDao implements IGenericDao<Client> {
    public ClientDao() {};

    @Override
    public Boolean save(Client entity) {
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
    public Client getEntity(String code) {
        return null;
    }
}
