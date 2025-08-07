package gr.geekit.pageObjects.android;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import com.google.common.collect.ImmutableMap;

import gr.geekit.utils.AndroidActions;
import io.appium.java_client.android.Activity;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class FormPage extends AndroidActions {
	//driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/nameField")).sendKeys("George Bourikas");
	AndroidDriver driver;
	public FormPage(AndroidDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	//like findElement, but will work through initElements
	@AndroidFindBy(id="com.androidsample.generalstore:id/nameField")
	private WebElement nameField;
	
	@AndroidFindBy(xpath = "//android.widget.RadioButton[@text=\"Female\"]")
	private WebElement femaleOption;
	
	@AndroidFindBy(xpath = "//android.widget.RadioButton[@text=\"Male\"]")
	private WebElement maleOption;
	
	@AndroidFindBy(id = "android:id/text1")
	private WebElement countryList;
	
	@AndroidFindBy(id = "com.androidsample.generalstore:id/btnLetsShop")
	private WebElement letsShopBtn;
	
	
	public void setNameField(String name) {
		nameField.sendKeys(name);
	}
	
	public void setGender(String gender) {
		if (gender.contains("female")) {
			femaleOption.click();
		} else {
			maleOption.click();
		}
	}
	
	public void countrySelection(String country) {
		countryList.click();
		scrollToText(country);
		driver.findElement(By.xpath("//android.widget.TextView[@text='"+country+"']")).click();
	}
	
	public ProductCatalog submitForm() throws InterruptedException {
		letsShopBtn.click();
		return new ProductCatalog(driver);
	}
	
	public void setActivity() {
		//set screen to homescreen
		//adb devices
		//adb shell dumpsys window | find "mCurrentFocus"
		
		Activity activity = new Activity("com.androidsample.generalstore", "com.androidsample.generalstore.MainActivity");
		driver.executeScript("mobile: startActivity", ImmutableMap.of(
					"intent", "com.androidsample.generalstore/com.androidsample.generalstore.MainActivity"
		));
	}
	
	
}
