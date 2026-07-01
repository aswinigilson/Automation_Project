package testspkg;

import org.testng.annotations.Test;

import org.testng.Assert;

import basepkg.BaseClass;
import pagepkg.CartPage;
import pagepkg.ProductPage;
import pagepkg.SearchPage;

public class SearchTest extends BaseClass {

    @Test
    public void verifySearch() throws InterruptedException {
    	test = extent.createTest("Nykaa Search Test");
        SearchPage sp = new SearchPage(driver);

        ProductPage pp = new ProductPage(driver);
        
        CartPage cp = new CartPage(driver);

        sp.searchProduct("Lipstick");

        Thread.sleep(3000);
        
        System.out.println("Product searched successfully");

        sp.selectFirstProduct();

        Thread.sleep(3000);

        pp.switchToProductWindow();

        Thread.sleep(3000);

        pp.addProductToBag();

        Thread.sleep(5000);
//        
//        System.out.println(driver.getCurrentUrl());
//        System.out.println(driver.getTitle());
        
        cp.openCart();

        Thread.sleep(5000);
        
        
        
        String productName = cp.getProductName();

        System.out.println("Product in Cart : " + productName);

        Assert.assertTrue(productName.toLowerCase().contains("lipstick"));

        System.out.println("Cart Validation Successful");
    }
}