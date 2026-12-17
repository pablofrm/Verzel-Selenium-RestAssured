package br.com.pablofrm.verzel.tests;
import br.com.pablofrm.verzel.api.CartApi;
import br.com.pablofrm.verzel.pages.*;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import static org.junit.jupiter.api.Assertions.*;
class VerzelStoreTest {
  WebDriver driver; ProductsPage products; CartPage cart; CartApi api=new CartApi();
  @BeforeEach void setup(){ChromeOptions o=new ChromeOptions();o.addArguments("--headless=new");driver=new ChromeDriver(o);products=new ProductsPage(driver);cart=new CartPage(driver);products.visit();}
  @AfterEach void tearDown(){if(driver!=null)driver.quit();}
  @Test void ctFun01FreteEDesconto(){products.addProduct("Mochila Urbana 20L",1);products.openCart();cart.applyCoupon("BEMVINDO10");assertTrue(cart.summary("Total").contains("109,90"));}
  @Test void ctDat02CupomInvalido(){products.addProduct("Mochila Urbana 20L",1);products.openCart();cart.applyCoupon("CUPOMFALSO99");assertTrue(cart.messageVisible("Cupom inválido."));}
  @Test void ctStr02ApiQuantidadeMaximaBugConhecido(){var r=api.calculate("{\"itens\":[{\"produtoId\":\"P005\",\"quantidade\":6}]}");assertEquals(200,r.statusCode(),"Bug conhecido: esperado 422, API retorna 200");}
}
