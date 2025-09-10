package test;

import dao.ClientDao;
import dao.mock.ClientDaoMock;
import domain.Client;
import org.junit.Assert;
import org.junit.Test;

public class ClientDaoTest {
    @Test
    public void testSaveMethod() {
        ClientDao clientDao = new ClientDao();
        Boolean result = clientDao.save(new Client("testSaveMethod", "testSaveMethod"));
        Assert.assertEquals(true, result);
    }

    @Test
    public void testSaveMethodMock() {
        ClientDaoMock clientDaoMock = new ClientDaoMock();
        Boolean result = clientDaoMock.save(new Client("testSaveMethodMock", "testSaveMethodMock"));
        Assert.assertEquals(true, result);
    }
}
