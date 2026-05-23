package test.danp.liveproject1;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import base.BasePage;
import base.ExtentManager;
import base.Hooks;
import pageObjects.Homepage;
import pageObjects.OrderFormDelivery;
import pageObjects.OrderFormPayment;
import pageObjects.OrderFormPersInfo;
import pageObjects.OrderFormShippingMethod;
import pageObjects.ShopContentPanel;
import pageObjects.ShopHomepage;
import pageObjects.ShopProductPage;
import pageObjects.ShoppingCart;

public class OrderCompleteTest extends Hooks {
	
	public OrderCompleteTest() throws IOException {
		super();
	}
	
	@Test
	public void endToEndTest() throws InterruptedException, IOException {
		ExtentManager.log("Starting OrderCompleteTest...");
		
		//Go to test store
		Homepage home = new Homepage();
		//Dismiss cookie popup first
		home.getCookie().click();
		home.getTestStoreLink().click();
		ExtentManager.pass("Have successfully reached store homepage");
		//Go to product one
		ShopHomepage shopHome = new ShopHomepage();
		shopHome.getProdOne().click();
		//Select M size
		ShopProductPage shopProd = new ShopProductPage();
		Select option = new Select(shopProd.getSizeOption());
		option.selectByVisibleText("M");
		//Increase quantity
		shopProd.getQuantIncrease().click();
		//Add to cart
		shopProd.getAddToCartBtn().click();
		//Go to checkout
		ShopContentPanel cPanel = new ShopContentPanel();
		cPanel.getCheckoutBtn().click();
		//Add promo code and proceed to checkout
		ShoppingCart cart = new ShoppingCart();
		cart.getHavePromo().click();
		cart.getPromoTextbox().sendKeys("20OFF");
		cart.getPromoAddBtn().click();
		cart.getProceedCheckoutBtn().click();
		Thread.sleep(2000);
		//Populate personal info and continue
		OrderFormPersInfo pInfo = new OrderFormPersInfo();
		pInfo.getGenderMr().click();
		pInfo.getFirstNameField().sendKeys("Dude");
		pInfo.getLastnameField().sendKeys("Ferguson");
		pInfo.getEmailField().sendKeys("dudeferguson@test.com");
		pInfo.getTermsConditionsCheckbox().click();
		pInfo.getContinueBtn().click();
		Thread.sleep(2000);
		//Populate order form delivery info and continue
		OrderFormDelivery orderDelivery = new OrderFormDelivery();
		orderDelivery.getAddressField().sendKeys("123 Main Street");
		orderDelivery.getCityField().sendKeys("Houston");
		Select state = new Select(orderDelivery.getStateDropdown());
		state.selectByVisibleText("Texas");
		orderDelivery.getPostcodeField().sendKeys("77021");
		orderDelivery.getContinueBtn().click();
		Thread.sleep(2000);
		//Populate shipping method info and continue
		OrderFormShippingMethod shipMethod = new OrderFormShippingMethod();
		shipMethod.getDeliveryMsgTextbox().sendKeys("If I am not in, please leave my delivery on my porch.");
		shipMethod.getContinueBtn().click();
		//Populate payment info and place order
		OrderFormPayment orderPay = new OrderFormPayment();
		orderPay.getPayByCheckRadioBtn().click();
		orderPay.getTermsConditionsCheckbox().click();
		orderPay.getOrderBtn().click();
		ExtentManager.pass("Have successfully placed order");
		
		Thread.sleep(2000);
	}
}
