package br.com.pablofrm.verzel.pages;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
public class ProductsPage {
  private final WebDriver driver; private final WebDriverWait wait;
  public ProductsPage(WebDriver driver){this.driver=driver;this.wait=new WebDriverWait(driver,Duration.ofSeconds(10));}
  public void visit(){driver.get("https://verzel-store.qa-test-verzel-store.workers.dev/");}
  public void addProduct(String name,int times){
    for(int i=0;i<times;i++){
      WebElement card=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//article[contains(.,'"+name+"')]")));
      card.findElement(By.xpath(".//button[contains(.,'Adicionar ao carrinho')]")).click();
    }
  }
  public void openCart(){driver.findElement(By.cssSelector("a[href='/carrinho']")).click();}
}
