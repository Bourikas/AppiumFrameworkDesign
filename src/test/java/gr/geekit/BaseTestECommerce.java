package gr.geekit;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import gr.geekit.pageObjects.android.FormPage;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class BaseTestECommerce {
	
	public AndroidDriver driver;
	public AppiumDriverLocalService service; 
	public FormPage formPage;
	@BeforeClass //this annotation makes the class work on the start
	public void ConfigureAppium () throws MalformedURLException, URISyntaxException {
		
		//starting appium server
		service = new AppiumServiceBuilder().withAppiumJS(new File("C:\\Users\\g.bourikas\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
				.withIPAddress("127.0.0.1").usingPort(4723).build(); //this pipeline builds a service of appium  server
		service.start();
		
		
		
		// android driver 
		// appium code -> appium server -> mobile
		// options gives desired setup to driver 
		UiAutomator2Options options = new UiAutomator2Options();
		options.setDeviceName("Bourifone");
		options.setChromedriverExecutable("C:\\\\Users\\\\g.bourikas\\\\eclipse-workspace\\\\AppiumTest\\\\src\\\\test\\\\java\\\\drivers\\\\chromedriver-win64\\\\chromedriver.exe");// solves the webview bug
		//choosing the app to test
//		options.setApp("C:\\Users\\g.bourikas\\eclipse-workspace\\AppiumTest\\src\\test\\java\\resources\\ApiDemos-debug.apk");
		options.setApp("C:\\Users\\g.bourikas\\eclipse-workspace\\AppiumTest\\src\\test\\java\\resources\\General-Store.apk"); 
		
		// starting a driver instance with the appium server url and desired options 
		driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); //time in seconds to wait for flaky tests
		formPage = new FormPage(driver);
	}
	
	@AfterClass //this annotation makes the class work on the end
	public void tearDown() {
		//stop server
				driver.quit();
				service.stop(); 
	}
	
	
}
