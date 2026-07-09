package pages;

import io.qameta.allure.Allure;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // ЛОКАТОРЫ
    private By backpack = By.xpath("//div[text()='Sauce Labs Backpack']");
    private  By bikeLight = By.xpath("//div[text()='Sauce Labs Bike Light']");
    private By checkout = By.id("checkout");
    private By continueShopping = By.id("continue-shopping");
    private By removeBackpack = By.id("remove-sauce-labs-backpack");
    private By removeBikeLight = By.id("remove-sauce-labs-bike-light");

    public CartPage(WebDriver driver, WebDriverWait wait){
        this.driver = driver;
        this.wait = wait;
    }
    /*

     * Проверка отображения Backpack в корзине.

     * Возвращает true, если товар найден.

     */
    public boolean isBackpackDisplayed(){
        Allure.step("Проверяем наличие Backpack в корзине");
        wait.until(ExpectedConditions.visibilityOfElementLocated(backpack));
        return driver.findElement(backpack).isDisplayed();
    }
   /*

     * Проверка отображения Bike Light в корзине.
   */
    public boolean isBikeLightDisplayed(){
        Allure.step("Проверяем наличие Bike Light в корзине");
        wait.until(ExpectedConditions.visibilityOfElementLocated(bikeLight));
        return driver.findElement(bikeLight).isDisplayed();
    }
    /*

     * Удаление Backpack из корзины.

     */
    public void removeBackpack(){
        Allure.step("Удаляем Backpack");
        wait.until(ExpectedConditions.elementToBeClickable(removeBackpack));
        driver.findElement(removeBackpack).click();
    }
    public void removeBikeLight(){
        Allure.step("Удаляем Bike Light");
        wait.until(ExpectedConditions.elementToBeClickable(removeBikeLight));
        driver.findElement(removeBikeLight).click();
    }
    /*

     * Переход к оформлению заказа.

     */
    public void checkout(){
        Allure.step("Нажимаем Checkout");
        wait.until(ExpectedConditions.elementToBeClickable(checkout));
        driver.findElement(checkout).click();
    }
    /*

     * Возврат на страницу товаров.

     */
    public void continueShopping(){
        Allure.step("Нажимаем Continue Shopping");
        wait.until(ExpectedConditions.elementToBeClickable(continueShopping));
        driver.findElement(continueShopping).click();
    }
    /*

     * Проверяет, что товара больше нет в корзине.

     * Если элемента нет, метод вернет false.

     */
    public boolean isBikeLightPresent(){
        return driver.getPageSource().contains("Sauce Labs Bike Light");
    }
}
