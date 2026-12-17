package br.com.pablofrm.verzel.pages;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.Map;
public class CartPage {
  private final WebDriver driver; private final WebDriverWait wait;
  private static final Map<String,String> KEYS=Map.of("Subtotal","subtotal","Desconto","desconto","Frete","frete","Total","total");
  public CartPage(WebDriver driver){this.driver=driver;this.wait=new WebDriverWait(driver,Duration.ofSeconds(10));}
  public void applyCoupon(String coupon){
    WebElement label=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[contains(.,'Cupom de desconto')]")));
    String id=label.getAttribute("for");
    WebElement input=driver.findElement(By.id(id));
    input.clear(); input.sendKeys(coupon);
    driver.findElement(By.xpath("//button[contains(.,'Aplicar cupom')]")).click();
  }
  public String summary(String term){return wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("dd[data-valor='"+KEYS.get(term)+"']"))).getText();}
  public boolean messageVisible(String text){return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(.,'"+text+"')]"))).isDisplayed();}
}
