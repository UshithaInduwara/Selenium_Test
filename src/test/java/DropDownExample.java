import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;

public class DropDownExample {

    WebDriver driver;
    @BeforeMethod
    public void OpenButtonTestPagea() {

        driver = new ChromeDriver();
        Dimension newsize = new Dimension(100,100);
        driver.manage().window().setSize(newsize);
        driver.get("https://www.leafground.com/Link.xhtml");
    }
}


//sample spring