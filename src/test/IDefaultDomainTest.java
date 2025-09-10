package test;

import dao.ClientDao;
import domain.Client;
import org.junit.Test;

public class IDefaultDomainTest {
    @Test
   public void saveTestMethod() {
        ClientDao clientDao = new ClientDao();
        Boolean result = clientDao.save(new Client());
        System.out.println(result);
//        Assert.assertEquals(true, result);
    }
}