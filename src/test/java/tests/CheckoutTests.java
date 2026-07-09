package tests;


import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

// ТЕСТЫ ОФОРМЛЕНИЯ ЗАКАЗА
public class CheckoutTests extends BaseTest {
    @Test (description =  "Успешное оформление заказа")
    public void  checkoutTest(){
        new LoginPage(driver,wait).login("standard_user", "secret_sauce");

        // Page items
        InventoryPage inventory = new InventoryPage(driver,wait);
        // Item add
        inventory.addBackpackToCart();
        // Cart
        inventory.openCart();

        // Cart Page
        CartPage cart = new CartPage(driver,wait);
        // Checkout process
        cart.checkout();
        // Creation of checkout page
        CheckoutPage checkout = new CheckoutPage(driver,wait);
        // Filling the user form
        checkout.fillInformation("John", "Doe", "10001");
        // Finishing order
        checkout.finishOrder();

        // Checkout Complete Page
        CheckoutCompletePage complete = new CheckoutCompletePage(driver,wait);
        // Success Message
        Assert.assertEquals(complete.getSuccessMessage(), "Thank you for your order!");
    }

    @Test (description = "Continue shopping после корзины")
    public void continueFromCartTest(){
        // Login
        new LoginPage(driver,wait).login("standard_user", "secret_sauce");

        // Item page
        InventoryPage inventory = new InventoryPage(driver,wait);
        inventory.addBackpackToCart();
        inventory.openCart();

        CartPage cart = new CartPage(driver,wait);
        // Back to Shopping
        cart.continueShopping();

        // Back to the item page
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
    }
}
