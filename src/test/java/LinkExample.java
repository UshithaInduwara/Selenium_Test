import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class LinkExample {

    WebDriver driver;
    @BeforeMethod
    public void linkExample() {

        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.leafground.com/link.xhtml");
    }

    @Test
    public void linkExample1() {
        //01)Take me to a dashboard
        WebElement homelink= driver.findElement(By.linkText("Go to Dashboard"));
        homelink.click();
        driver.navigate().back();

        //02) FInd my destination
        WebElement findlink= driver.findElement(By.partialLinkText("Find the URL"));
        findlink.click();
        driver.navigate().back();

        //03)Broken link
        WebElement broken = driver.findElement(By.linkText("Broken?"));
        broken.click();
        String title = driver.getTitle();
        if (title.contains("404")) {
            System.out.println("The link is broken");
        } else {
            System.out.println("The link is not broken");
        }
        driver.navigate().back();
         // 04)Duplicate link

         //05)How many links are available in this page?
        List<WebElement> alllinks = driver.findElements(By.tagName("a"));
        int pagelinkcount = alllinks.size();
        System.out.println("Total pages: " + pagelinkcount);
         //06)count layout link
        WebElement layoutlink = driver.findElement(By.className("layout-main-content"));
        List<WebElement> countoflayoutlinks = layoutlink.findElements(By.tagName("a"));
        System.out.println("Total links in selected area: " + countoflayoutlinks.size());

    }


}


//sample springboot