// ===== Selenium imports =====
import io.qameta.allure.Allure;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
// ===== TestNG imports =====
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest {

    @Test
    public void testMethod (){
        Allure.step("User authorization");

        // ===== Selenium: запуск браузера =====
    WebDriver driver = new ChromeDriver();

        // ===== Selenium: відкриття сторінки =====

    driver.get("https://www.saucedemo.com/");

        // ===== Selenium: введення логіна =====
        WebElement usernameInput = driver.findElement(By.id("user-name"));
        usernameInput.sendKeys("standard_user");

        // ===== Selenium: введення пароля =====
        WebElement passwordInput = driver.findElement(By.cssSelector("[data-test='password']"));
        passwordInput.sendKeys("secret_sauce");


        // ===== Selenium: натискання кнопки Login =====
        WebElement loginButton = driver.findElement(By.xpath ("//input[@id='login-button']"));
        loginButton.click();

        // ===== TestNG: перевірка результату =====
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));

    driver.quit();
  }
}
