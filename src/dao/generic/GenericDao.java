package dao.generic;

import database.DataBase;
import domain.defaultDomain.DefaultDomain;

public class GenericDao<T extends DefaultDomain> implements IGenericDao<T>{
    public GenericDao() {};

    @Override
    public Boolean save(T entity) {
        DataBase dataBase = DataBase.getInstance();

        if(dataBase.getMap(entity.getTypeClass()).containsKey(entity.getCodigo())) {
            System.out.println("os dados ja foram salvos");

            return false;
        } else {
            dataBase.getMap(entity.getTypeClass()).put(entity.getCodigo(), entity);

            return true;
        }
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
    public T getEntity(String code) {
        return null;
    }
}
