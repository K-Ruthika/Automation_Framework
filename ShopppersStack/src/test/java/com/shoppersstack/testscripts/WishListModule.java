package com.shoppersstack.testscripts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.Keys;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.shoppersstack.generics.BaseClass;

@Listeners(com.shoppersstack.generics.ListenerImplementation.class)
public class WishListModule extends BaseClass{
	@Test
	public void addProductToWishlist() throws EncryptedDocumentException, IOException {
		String productName = futlis.getExcelData("ShoppersStack", 1, 1);
		homePage.getSearchTxtBox().sendKeys(productName,Keys.ENTER);
		homePage.getSearchIcon().click();
		homePage.getAddToCartBtn().click();
		homePage.getCartIcon().click();
		homePage.getFavBtn().click();
		homePage.getAccountSettingIcon().click();
		homePage.getMyWishlistLink().click();
		homePage.getAddToCartBtn().click();
	}
	
}
