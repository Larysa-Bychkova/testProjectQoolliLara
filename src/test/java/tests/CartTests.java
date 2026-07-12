package tests;

  //* TEST SUITES


import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.InventoryPage;
import pages.LoginPage;

public class CartTests extends BaseTest {
    // Add 1 Item to Cart
    @Test (description = "Добавление одного товара в корзину")
    public void addOneItemToCartTest(){
        // Login
        new LoginPage(driver,wait).login("standard_user", "secret_sauce");

        // Add item
        InventoryPage inventory = new InventoryPage(driver,wait);
        inventory.addBackpackToCart();
        // Check cart badge
        Assert.assertEquals(inventory.getCartBadge(), "1");
        // Open Cart
        inventory.openCart();
       //  // Check item in cart
        CartPage cartPage = new CartPage(driver,wait);
        Assert.assertTrue(cartPage.isBackpackDisplayed());
    }

    // Add two Items to Cart
    @Test (description = "Добавление двух товаров в корзину")
    public void addTwoItemsToCartTest(){
        new LoginPage(driver,wait).login("standard_user", "secret_sauce");

        InventoryPage inventory = new InventoryPage(driver,wait);
        inventory.addBackpackToCart();
        inventory.addBikeLightToCart();
        Assert.assertEquals(inventory.getCartBadge(),"2");

        inventory.openCart();
        CartPage cartPage = new CartPage(driver,wait);
        // Verify both items in Cart
        Assert.assertTrue(cartPage.isBackpackDisplayed());
        Assert.assertTrue(cartPage.isBikeLightDisplayed());
    }
    // Verify product in Cart
    @Test (description = "Проверка отображения товара в корзине")
    public   void verifyBackpackInCartTest(){
        //  Login
        new LoginPage(driver,wait).login("standard_user", "secret_sauce");
        // Add Backpack
        InventoryPage inventoryPage = new InventoryPage(driver,wait);
        inventoryPage.addBackpackToCart();
        // Open Cart
        inventoryPage.openCart();
        // Cart Page
        CartPage cartPage = new CartPage(driver,wait);
        // Verify Backpack
        Assert.assertTrue(cartPage.isBackpackDisplayed());
    }

    // Remove one item from Cart
    @Test (description = "Удаление BikeLight товара из корзины")
    public void removeOneItemFromCartTest(){
        // Login
        new LoginPage(driver,wait).login("standard_user", "secret_sauce");
        // Inventory
        InventoryPage inventoryPage = new InventoryPage(driver,wait);
        inventoryPage.addBackpackToCart();
        inventoryPage.addBikeLightToCart();
        Assert.assertEquals(inventoryPage.getCartBadge(),"2");
        // Open Cart
        inventoryPage.openCart();
        // Cart
        CartPage cartPage = new CartPage(driver,wait);
        Assert.assertTrue(cartPage.isBikeLightDisplayed());
        cartPage.removeBikeLight();
        // Verify remove from Cart
        Assert.assertFalse(cartPage.isBikeLightPresent());
        Assert.assertTrue(cartPage.isBackpackDisplayed());
        }

        // Checkout with empty Cart
    @Test (description = "Проверка перехода к Checkout с пустой корзиной")
     public void checkoutWithEmptyCartTest(){
        // Login
        new LoginPage(driver,wait).login("standard_user", "secret_sauce");
        // Open Cart
        InventoryPage inventoryPage = new InventoryPage(driver,wait);
        inventoryPage.openCart();
        // Checkout
        CartPage cartPage = new CartPage(driver,wait);
        cartPage.checkout();
        // Verify  Checkout page opened
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-one"));
    }
        // Cancel Checkout
     @Test (description = "Отмена оформления заказа")
     public void cancelCheckoutTest(){

        // Login
         new LoginPage(driver,wait).login("standard_user", "secret_sauce");

         // Inventory
         InventoryPage inventoryPage = new InventoryPage(driver,wait);
         inventoryPage.addBackpackToCart();
         inventoryPage.openCart();

         // Cart
         CartPage cart = new CartPage(driver,wait);
         cart.checkout();

         // Checkout Information
         CheckoutPage checkout = new CheckoutPage(driver,wait);
         checkout.cancelCheckout();

         // Verify user returned to Cart
         Assert.assertTrue(driver.getCurrentUrl().contains("cart"));
     }
}
