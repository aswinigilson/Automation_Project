package pagepkg;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchPage {

    WebDriver driver;

    @FindBy(xpath="//*[@id='headerMenu']/div[2]/div[1]/div/form/input")
    WebElement searchBox;

    @FindBy(xpath="//*[@id='product-list-wrap']/div[1]/div/div[1]/a/div[1]/img")
    WebElement firstProduct;

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void searchProduct(String product) {

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOf(searchBox));

        searchBox.sendKeys(product);
        searchBox.sendKeys(Keys.ENTER);
    }

    public void selectFirstProduct() {

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(firstProduct));

        firstProduct.click();
    }
}