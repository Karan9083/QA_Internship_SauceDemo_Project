
package internship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class SauceDemo_Project_Week1{

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.saucedemo.com/");
            
            //Test1
            driver.findElement(By.id("user-name")).sendKeys("admin123");
            Thread.sleep(2000);
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            Thread.sleep(2000);
            driver.findElement(By.id("login-button")).click();
            Thread.sleep(4000);
            //Test2
            driver.findElement(By.id("user-name")).clear();
            driver.findElement(By.id("user-name")).sendKeys(" ");
            Thread.sleep(2000);
            driver.findElement(By.id("password")).clear();
            driver.findElement(By.id("password")).sendKeys(" ");
            Thread.sleep(2000);
            driver.findElement(By.id("login-button")).click();
            Thread.sleep(4000);
                                    
            // Re-enter With Correct user-name and password
            driver.findElement(By.id("user-name")).clear();
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            Thread.sleep(2000);            
            driver.findElement(By.id("password")).clear();
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            Thread.sleep(2000);
            driver.findElement(By.id("login-button")).click();
            Thread.sleep(4000);
            
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement products = wait.until(
            		ExpectedConditions.visibilityOfElementLocated(By.className("title")));

            //Result
            if (products.getText().equals("Products")) {
                System.out.println("TEST PASSED: Login successful");
            } else {
                System.out.println("TEST FAILED: Incorrect page");
            }

            driver.quit();      
    }
}
