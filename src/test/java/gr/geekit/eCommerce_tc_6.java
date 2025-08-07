package gr.geekit;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import gr.geekit.pageObjects.android.CartPage;
import gr.geekit.pageObjects.android.ProductCatalog;
public class eCommerce_tc_6 extends BaseTestECommerce{
	
	
	
	@Test
	public void FalseFillForm () throws InterruptedException {
		Thread.sleep(5000);
		formPage.submitForm();
		
	}
	@Test(dataProvider = "getData")
	public void FillForm (String name, String gender, String country) throws InterruptedException {
		Thread.sleep(1000);
		formPage.setNameField(name);
		formPage.setGender(gender);
		formPage.countrySelection(country);
		ProductCatalog productCatalog = formPage.submitForm();
		productCatalog.scrollToAddToCartByIndex(0);
		productCatalog.scrollToAddToCartByIndex(0);
		CartPage cartPage = productCatalog.goToCardPage();
		// Assert.assertEquals(cartPage.checkSums(), true);
		System.out.println("checked");
		cartPage.clickCheckBox();
		cartPage.clickProceedBtn();
			
		
		
	}
	@BeforeMethod
	public void preSetup() {

		formPage.setActivity(); //send to home page
		
	}
	@DataProvider
	public Object [][] getData() {
		return new Object[][] {{"Giorgos Bourikas", "male", "Argentina"},{"Marilisa Koroniotaki", "female", "Austria"}};
	}

}
