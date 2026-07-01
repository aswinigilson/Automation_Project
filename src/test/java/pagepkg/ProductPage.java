package pagepkg;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {

    WebDriver driver;

    @FindBy(xpath="//*[@id=\"app\"]/div[1]/div[2]/div[1]/div[2]/div/div[1]/div[7]/div[1]/div/button")
    WebElement addToBag;

    public ProductPage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void switchToProductWindow() {

        String parent = driver.getWindowHandle();

        Set<String> allWindows = driver.getWindowHandles();

        for(String win : allWindows) {

            if(!win.equals(parent)) {

                driver.switchTo().window(win);
                break;
            }
        }
    }

    public void addProductToBag() {

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.elementToBeClickable(addToBag));

        addToBag.click();

        System.out.println("Product added to bag");
    }
}