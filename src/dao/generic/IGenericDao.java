package dao.generic;

public interface IGenericDao<T> {
    Boolean save(T entity);
    Boolean delete(String code);
    Boolean edit(String code);
    T getEntity(String code);
}
