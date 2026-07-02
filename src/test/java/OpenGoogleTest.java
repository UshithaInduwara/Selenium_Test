import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class OpenGoogleTest {

    @Test
    public void googleTest(){
        WebDriver driver = new ChromeDriver();
        driver.get("https://duckduckgo.com");
        driver.findElement(By.name("q")).sendKeys("leafground.com" + Keys.ENTER);
        //driver.get("https://www.google.com");
        //driver.findElement(By.name("q")).sendKeys("Sri Lanka"+ Keys.ENTER);
        //driver.quit();
    }
}


//sample spring
