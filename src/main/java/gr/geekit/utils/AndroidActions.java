package gr.geekit.utils;

import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebElement;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class AndroidActions {
	
	AndroidDriver driver;
	public AndroidActions(AndroidDriver driver) {
		this.driver = driver;
	}
	
	
	public void longPressAction(WebElement webEle, int duration) {
		driver.executeScript("mobile: longClickGesture", 
				ImmutableMap.of("elementId", ((RemoteWebElement)webEle).getId(),
						"duration", duration));
	}
	
	public void ScrollToEndFunction() {
		boolean canScrollMore;
		do {
			canScrollMore = (Boolean) driver.executeScript("mobile: scrollGesture", ImmutableMap.of(
					"left", 100, 
					"top", 100,
					"width", 200,
					"height", 200,
					"direction", "down",
					"percent", 3.0
					));
		} while (canScrollMore);
	}
	
	public void ScrollLeftAction(WebElement firstImage, String direction) {
		driver.executeScript("mobile: swipeGesture", ImmutableMap.of(
			    "elementId", ((RemoteWebElement)firstImage).getId(),
				"direction", direction,
			    "percent", 0.25
			));
	}
	public void tapByCoordinates(int x, int y) {
	    PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
	    Sequence tap = new Sequence(finger, 1);

	    // Move to (x, y)
	    tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y));

	    // Finger down and up to simulate tap
	    tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
	    tap.addAction(new Pause(finger, Duration.ofMillis(100)));
	    tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

	    driver.perform(Arrays.asList(tap));
	}
	
	public void scrollToText(String text) {
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\""+text+"\"));"));
	}
	
	public void scrollToAddToCartByIndex(int index) {
		for (int i = 0; i <= index; i++) {
			driver.findElement(AppiumBy.androidUIAutomator(
				"new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView("
				+ "new UiSelector().text(\"ADD TO CART\"));"
			)).click();
		}
	}
}
