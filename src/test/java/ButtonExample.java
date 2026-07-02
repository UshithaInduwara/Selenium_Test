import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
//sample
public class ButtonExample {

    WebDriver driver;
    @BeforeMethod
    public void OpenLinkTestPage() {

        driver = new ChromeDriver();
        Dimension newsize = new Dimension(100,100);
        driver.manage().window().setSize(newsize);
        driver.get("https://www.leafground.com/button.xhtml");
    }
    @Test
    public void buttonTest() {
            // 01)find and click the button
         WebElement findbutton = driver.findElement(By.id("j_idt88:j_idt90"));
         findbutton.click();
         String expectedTitle = "Dashboard";
         String actualTitle = driver.getTitle();
        if (expectedTitle.equals(actualTitle)) {
            System.out.println("Navigation successful. Title: " + actualTitle);
            driver.navigate().back();

            // 02)Confirm if the button is disabled.
            boolean disabledButton = driver.findElement(By.id("j_idt88:j_idt90")).isEnabled();
            System.out.println(disabledButton);

            // 03)Find the position of the Submit button
            WebElement submitButton = driver.findElement(By.id("j_idt88:j_idt94"));
            int x = submitButton.getLocation().getX();
            int y = submitButton.getLocation().getY();
            System.out.println("Submit button position: (" + x + ", " + y + ")");

            // 04)Find the color of the button
            WebElement buttoncolor = driver.findElement(By.id("j_idt88:j_idt96"));
            String color = buttoncolor.getCssValue("background-color");
            System.out.println("Color: " + color);

            // 05) Find the height and width of this button
            WebElement size= driver.findElement(By.id("j_idt88:j_idt98"));
            int heightbutton = size.getSize().getHeight();
            int weidthbutton = size.getSize().getWidth();
            System.out.println("Button size (heignt and weidth)" + heightbutton + " " + weidthbutton);

        }
    }
}
