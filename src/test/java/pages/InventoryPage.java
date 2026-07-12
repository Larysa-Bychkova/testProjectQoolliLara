package pages;

/* Page Object страницы Products (Inventory)


 */

import io.qameta.allure.Allure;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class InventoryPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By backpack = By.id("add-to-cart-sauce-labs-backpack"); // Кнопка добавления рюкзака.
    private By bikeLight = By.id("add-to-cart-sauce-labs-bike-light");
    private By cartButton = By.className("shopping_cart_link"); // Значок корзины.
    private By cartBadge = By.className("shopping_cart_badge"); // Счетчик товаров в корзине.
    private  By menuButton = By.id("react-burger-menu-btn"); // Кнопка открытия бокового меню.
    private By logout = By.id("logout_sidebar_link"); // Кнопка Logout.
    private By title = By.className("title"); // Заголовок страницы Products.
    private By sortDropdown = By.className("product_sort_container"); // Выпадающий список сортировки.


  public InventoryPage (WebDriver driver, WebDriverWait wait){ // Конструктор класса.
      this.driver = driver;
      this.wait = wait;
  }

    /*

     * Добавление рюкзака в корзину.

     */
    public  void addBackpackToCart(){
        Allure.step("Добавление Sauce Labs Backpack в корзину");
        wait.until(ExpectedConditions.elementToBeClickable(backpack)); // Ждем появления кнопки.
        driver.findElement(backpack).click(); // Нажимаем кнопку Add to cart.
    }

    /*

     * Добавление Bike Light в корзину.

     */

    public  void addBikeLightToCart(){
        Allure.step("Добавление фонаря в корзину"); // Добавляем шаг в отчет Allure.
        wait.until(ExpectedConditions.elementToBeClickable(bikeLight));
        driver.findElement(bikeLight).click();
    }

    /*

     * Открытие корзины.

     */

    public  void openCart(){
        Allure.step("Открытие корзины");
        wait.until(ExpectedConditions.elementToBeClickable(cartButton));
        driver.findElement(cartButton).click();
    }

    /*

     * Получение количества товаров в корзине.

     */

    public String getCartBadge(){
        Allure.step("Получение количества товаров в корзине");
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge));
       return driver.findElement(cartBadge).getText();
    }

    /*

     * Выход из аккаунта.

     */
    public void logout(){
        Allure.step("Выход из аккаунта");

        WebElement menu = wait.until(ExpectedConditions.elementToBeClickable(menuButton));
        menu.click();

        WebElement logoutButton = wait.until(ExpectedConditions.elementToBeClickable(logout));
        logoutButton.click();
    }

    /*

     * Получение названия страницы.

     */
    public String getTitle(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(title));
        return driver.findElement(title).getText();
    }


    /*

     * Проверка Url, что пользователь находится на странице Products (inventory).

     */

    public boolean isInventoryPageDisplayed(){
        return driver.getCurrentUrl().contains("inventory");
    }
}
