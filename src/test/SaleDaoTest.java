package test;

import dao.SaleDao;
import dao.mock.SaleDaoMock;
import domain.Sale;
import org.junit.Assert;
import org.junit.Test;

public class SaleDaoTest {
    @Test
    public void saveTestMethod() {
        SaleDao saleDao = new SaleDao();
        Boolean result = saleDao.save(new Sale());
        Assert.assertEquals(true, result);
    }

    @Test
    public void saveTestMethodMock() {
        SaleDaoMock saleDaoMock = new SaleDaoMock();
        Boolean result = saleDaoMock.save(new Sale());
        Assert.assertEquals(true, result);
    }
}
