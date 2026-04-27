package docker;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class EdgeTest1 {

	@Test
 
    public void test() throws Exception {
		EdgeOptions options = new EdgeOptions();

    URL url = new URL("http://localhost:4444/wd/hub");

    RemoteWebDriver driver = new RemoteWebDriver(url, options);

    driver.get("https://www.amazon.com/");

    Thread.sleep(10000);
    
    System.out.println("Title of the page: " + driver.getTitle());

    driver.quit();
}
}
