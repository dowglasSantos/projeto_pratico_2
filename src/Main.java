import dao.generic.GenericDao;
import database.DataBase;
import domain.Client;
import domain.Product;
import domain.Sale;

public class Main {
    public static void main(String[] args) {
        System.out.println("Projeto Pratico 2");

        Client client = new Client("001", "huemay");
        Product product = new Product("564879", "PS5");
        Sale sale = new Sale(client, product);

        GenericDao genericDao = new GenericDao();

        genericDao.save(client);
        genericDao.save(product);
        genericDao.save(sale);

        DataBase dataBase = DataBase.getInstance();
        dataBase.getAllRegisters();
    }
}