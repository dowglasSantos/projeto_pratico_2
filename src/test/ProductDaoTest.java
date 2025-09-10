package test;

import dao.ProductDao;
import dao.mock.ProductDaoMock;
import domain.Product;
import org.junit.Assert;
import org.junit.Test;

public class ProductDaoTest {
    @Test
    public void testSaveMethod() {
        ProductDao productDao = new ProductDao();
        Boolean result = productDao.save(new Product("testSaveMethod", "testSaveMethod"));
        Assert.assertEquals(true, result);
    }

    @Test
    public void testSaveMethodMock() {
        ProductDaoMock productDaoMock = new ProductDaoMock();
        Boolean result = productDaoMock.save(new Product("testSaveMethodMock", "testSaveMethodMock"));
        Assert.assertEquals(true, result);
    }
}
