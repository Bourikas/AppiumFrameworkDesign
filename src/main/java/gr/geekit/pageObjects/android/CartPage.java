package gr.geekit.pageObjects.android;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import gr.geekit.utils.AndroidActions;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class CartPage extends AndroidActions{
	AndroidDriver driver;
	public CartPage(AndroidDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	

	@AndroidFindBy(id = "com.androidsample.generalstore:id/toolbar_title")
	private WebElement toolbarTitle;
	
	@AndroidFindBy(id = "com.androidsample.generalstore:id/productPrice")
	private List<WebElement> productPrices;
	
	@AndroidFindBy(id = "com.androidsample.generalstore:id/totalAmountLbl")
	private WebElement totalAmountWebElement;
	
	@AndroidFindBy(xpath = "//android.widget.CheckBox[@text=\"Send me e-mails on discounts related to selected products in future\"]")
	private WebElement checkBox;
	
	@AndroidFindBy(id = "com.androidsample.generalstore:id/btnProceed")
	private WebElement proceedBtn;
	
	
	

	public void checkIfCart(){
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.textToBePresentInElementValue(toolbarTitle, "Cart"));
	}
	
	public boolean checkSums () {
		int priceListSize = productPrices.size();
		Double calculatedSum = 0.0;
		for (int i = 0; i< priceListSize; i++) {
			String price = productPrices.get(i).getText();
			Double formattedPrice = Double.parseDouble(price.substring(1));
			calculatedSum += formattedPrice;
		}
		String totalAmount = totalAmountWebElement.getText().substring(1);
		Double formattedTotalAmount = Double.parseDouble(totalAmount);
		return calculatedSum == formattedTotalAmount;	
	}

	public void clickCheckBox() {
		checkBox.click();
	}
	
	public void clickProceedBtn() {
		proceedBtn.click();
	}
}
