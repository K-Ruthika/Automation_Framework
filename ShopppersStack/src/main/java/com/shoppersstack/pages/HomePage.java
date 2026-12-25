package com.shoppersstack.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	@FindBy(id = "search")
	private WebElement searchTxtBox;
	
	@FindBy(id = "searchBtn")
	private WebElement searchIcon;
	
	@FindBy(id = "cart")
	private WebElement cartIcon;
	
	@FindBy(xpath = "//div[contains(@class,'MuiAvatar-root')]")
	private WebElement accountSettingIcon;
	
	@FindBy(xpath = "(//*[@data-testid='FavoriteIcon'])[1]")
	private WebElement favBtn;
	
	@FindBy(xpath = "(//button[@type='button'])[1]")
	private WebElement addToCartBtn;
	
	@FindBy(xpath = "(//button[@type='button'])[2]")
	private WebElement removeFromCartBtn;
	
	@FindBy(xpath = "//button[text()='Yes']")
	private WebElement confirmRemoveYes;
	
	@FindBy(xpath = "id=buynow_fl")
	private WebElement buyNowBtn;
	
	@FindBy(xpath = "id=190361")
	private WebElement addressRadioBtn;
	
	@FindBy(xpath = "//div[@class='selectaddress_proceed__qiGsK']")
	private WebElement addressProceedBtn;
	
	@FindBy(name = "radio-buttons-group")
	private WebElement paymentRadioBtn;
	
	@FindBy(xpath = "//div[@class='payment_actionBtn__2KSX+']")
	private WebElement paymentProceedBtn;
	
	@FindBy(xpath = "//li[text()='My Profile']")
	private WebElement myProfileLink;
	
	@FindBy(xpath = "//li[text()='Wish List']")
	private WebElement myWishlistLink;
	
	@FindBy(xpath = "//li[text()='My Orders']")
	private WebElement myOrdersLink;
	
	@FindBy(xpath = "//li[text()='My Likes']")
	private WebElement myLikesLink;
	
	@FindBy(xpath = "//li[text()='Logout']")
	private WebElement logoutLink;
	
	@FindBy(xpath = "(//button[text()='Cancel Order'])[1]")
	private WebElement orderCancelBtn;
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getSearchTxtBox() {
		return searchTxtBox;
	}

	public WebElement getSearchIcon() {
		return searchIcon;
	}

	public WebElement getCartIcon() {
		return cartIcon;
	}

	public WebElement getAccountSettingIcon() {
		return accountSettingIcon;
	}

	public WebElement getFavBtn() {
		return favBtn;
	}

	public WebElement getAddToCartBtn() {
		return addToCartBtn;
	}

	public WebElement getRemoveFromCartBtn() {
		return removeFromCartBtn;
	}

	public WebElement getConfirmRemoveYes() {
		return confirmRemoveYes;
	}

	public WebElement getBuyNowBtn() {
		return buyNowBtn;
	}

	public WebElement getAddressRadioBtn() {
		return addressRadioBtn;
	}

	public WebElement getAddressProceedBtn() {
		return addressProceedBtn;
	}

	public WebElement getPaymentRadioBtn() {
		return paymentRadioBtn;
	}

	public WebElement getPaymentProceedBtn() {
		return paymentProceedBtn;
	}

	public WebElement getMyProfileLink() {
		return myProfileLink;
	}

	public WebElement getMyWishlistLink() {
		return myWishlistLink;
	}

	public WebElement getMyOrdersLink() {
		return myOrdersLink;
	}

	public WebElement getMyLikesLink() {
		return myLikesLink;
	}

	public WebElement getLogoutLink() {
		return logoutLink;
	}

	public WebElement getOrderCancelBtn() {
		return orderCancelBtn;
	}

	
	
}
