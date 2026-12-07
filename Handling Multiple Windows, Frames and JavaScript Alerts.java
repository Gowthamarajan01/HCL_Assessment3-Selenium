import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.Alert;
import org.openqa.selenium.chrome.ChromeDriver;
public class InsurancePolicyTest {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://example.com/insurance");
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("admin123");
        driver.findElement(By.id("login")).click();
        String parentWindow = driver.getWindowHandle();
        driver.findElement(By.id("policyDetails")).click();
        Set<String> allWindows = driver.getWindowHandles();
        for (String window : allWindows) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }
        System.out.println("Switched to Child Window");
        driver.switchTo().frame("customerFrame");
        String customerName = driver.findElement(By.id("customerName")).getText();
        String customerId = driver.findElement(By.id("customerId")).getText(); 
        System.out.println("Customer Name: " + customerName);
        System.out.println("Customer ID: " + customerId);
        driver.switchTo().defaultContent();
        driver.findElement(By.id("deletePolicy")).click();              
        Alert alert = driver.switchTo().alert();
        String alertMessage = alert.getText();
        System.out.println("Alert: " + alertMessage);
        alert.accept();
        System.out.println("Policy Deleted Successfully");
        driver.close();
        driver.switchTo().window(parentWindow);
        System.out.println("Returned to Parent Window");
        driver.quit();
    }
}
