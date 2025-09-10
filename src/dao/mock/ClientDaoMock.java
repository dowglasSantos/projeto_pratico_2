package dao.mock;

import dao.generic.IGenericDao;
import domain.Client;

public class ClientDaoMock implements IGenericDao<Client> {
    @Override
    public Boolean save(Client entity) {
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
    public Client getEntity(String code) {
        return new Client("undefined", "undefined");
    }
}
