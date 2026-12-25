package com.shoppersstack.testscripts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.shoppersstack.generics.BaseClass;

@Listeners(com.shoppersstack.generics.ListenerImplementation.class)
public class LikesModule extends BaseClass{
	@Test
	public void LikesToBuy() throws EncryptedDocumentException, IOException {
		homePage.getAccountSettingIcon().click();
		homePage.getMyLikesLink().click();
		homePage.getAddToCartBtn().click();
		homePage.getCartIcon().click();
		homePage.getBuyNowBtn().click();
		homePage.getAddressRadioBtn().click();
		homePage.getAddressProceedBtn().click();
		homePage.getPaymentRadioBtn().click();
		homePage.getPaymentProceedBtn().click();
	}

}
