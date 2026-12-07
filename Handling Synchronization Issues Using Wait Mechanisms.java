import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
public class Main{
  public static void main(String[]args{
     WebDriver d = new ChromeDriver();
    try{
      d.manage().window().maximize();
      d.get("https://www.google.com");
      WebDriver wait = new WebDriverWait(d,Durations.ofSeconds(10));
      d.findElement(By.id("username")).sendKeys("customer01");
            d.findElement(By.id("password")).sendKeys("Secret@123");
            d.findElement(By.id("loginBtn")).click();

            By accountBalanceLocator = By.cssSelector("[data-testid='account-balance']");
            WebElement balanceElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(accountBalanceLocator)
            );

            String balanceText = balanceElement.getText().trim();
            System.out.println("Account Balance: " + balanceText);
        } finally {
            driver.quit();
        }
    }
}
    
