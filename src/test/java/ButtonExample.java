import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeMethod;

public class ButtonExample {

    WebDriver driver;
    @BeforeMethod
    public void linkExample() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.leafground.com/button.xhtml;jsessionid=node0wip36rfidtcbpcuru7o04xkr16977233.node0");
    }
}
