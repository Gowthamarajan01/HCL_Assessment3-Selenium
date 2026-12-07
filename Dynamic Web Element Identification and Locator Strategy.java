import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginButtonExample {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get("https://example-ecommerce.com");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            By loginButtonLocator = By.cssSelector("button[id^='login_btn_']");

            WebElement loginButton = wait.until(
                ExpectedConditions.elementToBeClickable(loginButtonLocator)
            );
            loginButton.click();
        } finally {
            driver.quit();
        }
    }
}
