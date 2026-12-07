
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class DynamicTable {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://example.com/banking");
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='transactionTable']//tr"));
        System.out.println("Total Rows: " + rows.size());
        List<WebElement> columns = driver.findElements(By.xpath("//table[@id='transactionTable']//tr[1]/*"));
        System.out.println("Total Columns: " + columns.size());
        WebElement customer = driver.findElement(By.xpath("//tr[td[1]='C102']"));
        System.out.println("Customer Details: " + customer.getText());   
        String amount = customer.findElement(By.xpath("./td[4]")).getText();
        String status = customer.findElement(By.xpath("./td[5]")).getText();
        System.out.println("Amount: " + amount);
        System.out.println("Status: " + status);
        for (int i = 1; i < rows.size(); i++) {
            List<WebElement> cells = rows.get(i).findElements(By.tagName("td"));
            for (int j = 0; j < cells.size(); j++) {
                System.out.print(cells.get(j).getText() + " | ");
            }
            System.out.println();
        }
        if (status.equals("Success")) {
            System.out.println("Transaction Successful" );
        } else {
            System.out.println("Transaction Not Successful");
        }
        driver.quit();
    }
}
