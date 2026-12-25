package com.shoppersstack.testscripts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.Keys;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.shoppersstack.generics.BaseClass;

@Listeners(com.shoppersstack.generics.ListenerImplementation.class)
public class OrdersModule extends BaseClass{
	@Test
	public void cancelOrder() throws EncryptedDocumentException, IOException {
		String productName = futlis.getExcelData("ShoppersStack", 1, 1);
		homePage.getSearchTxtBox().sendKeys(productName,Keys.ENTER);
		homePage.getSearchIcon().click();
		homePage.getAddToCartBtn().click();
		homePage.getCartIcon().click();
		homePage.getBuyNowBtn().click();
		homePage.getAddressRadioBtn().click();
		homePage.getAddressProceedBtn().click();
		homePage.getPaymentRadioBtn().click();
		homePage.getPaymentProceedBtn().click();
		homePage.getAccountSettingIcon().click();
		homePage.getMyOrdersLink().click();
		homePage.getOrderCancelBtn().click();
	}
}
