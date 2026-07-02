import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TextBoxExample {

    WebDriver driver;
    @BeforeMethod
    public void linkExample() throws InterruptedException {
         //When you using this need send parameter value to the ChromeDriver()
        // ChromeOptions chromeOptions = new ChromeOptions();
       // chromeOptions.setBrowserVersion("122");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.leafground.com/input.xhtml");
        Thread.sleep(3000);
    }

    @Test
    public void textBoxTests() {
        // 01)Type your name
        WebElement name = driver.findElement(By.id("j_idt88:name"));
        name.sendKeys("Ushitha");

        //02)Type country or this city
        WebElement country = driver.findElement(By.id("j_idt88:j_idt91"));
        country.clear();
        country.sendKeys("Sri Lanka");

        //03)verify text box disabled
        boolean enablevalue = driver.findElement(By.id("j_idt88:j_idt93")).isEnabled();
        System.out.println(enablevalue);

        //04)clear the typed text
        WebElement clearText = driver.findElement(By.xpath("//*[@id='j_idt88:j_idt95']"));
        clearText.clear();
        //05)Retrive the typed text
        WebElement retrievedText = driver.findElement(By.xpath("//*[@id='j_idt88:j_idt97']"));
        String value = retrievedText.getAttribute("My learning is superb so far.");
        System.out.println(value);

        //06)Type your enmail and tab,confirm control moved to next element
        driver.findElement(By.id("j_idt88:j_idt99")).sendKeys("ushithainduwara40@gmail.com"+ Keys.TAB + "Confirmed control moved to the next element" );

        //07)text editor
        driver.findElement(By.xpath("//*[@id='j_idt88:j_idt103_editor']/div[1]")).sendKeys("This is a text editor");
    }



}


//sample