
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
public class CollegeRegistration {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://example.com/admission");
        driver.findElement(By.id("studentName")).sendKeys("Gowtham");            
        driver.findElement(By.id("male")).click();
        WebElement dept = driver.findElement(By.id("department"));          
        Select s = new Select(dept);
        s.selectByVisibleText("Computer Science");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));            
        WebElement java = wait.until( ExpectedConditions.elementToBeClickable(By.id("java")));      
        java.click();
        WebElement python = wait.until(ExpectedConditions.elementToBeClickable(By.id("python")));          
        python.click();
        WebElement selenium = wait.until(ExpectedConditions.elementToBeClickable(By.id("selenium")));  
        selenium.click();
        driver.findElement(By.id("certificate")).sendKeys("C:\\Documents\\Certificate.pdf");       
        driver.findElement(By.id("submit")).click();
        String message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("successMessage"))).getText();        
        System.out.println(message);
        driver.quit();
    }
}
