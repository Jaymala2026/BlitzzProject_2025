package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ShowMePage {

	public WebDriver driver;
	
//	By newSessionButton = By.xpath("//*[@id=\"root\"]/div[4]/div[2]/div/div/div/div/button");
	
	By newSessionButton = By.xpath("//button[@class=\"btn btn-primary btn-sm\"]");
	By referenceField = By.xpath("//input[contains(@class,'form-control-grey') and @placeholder='Add Title/Reference']");
	By enterSessionDetailsNextButton = By.xpath("//button[text()='Next']");
	
	By copyGuestURL = By.xpath("//div[@title='Copy guest URL']//button[@class='btn action-link-btn btn-primary']");
	By joinSessionAgentSide = By.xpath("//span[normalize-space()='Join Session']");

	By inviteSmsTab = By.xpath("//button[@id='invite-sms-tab']");
//	By smsCountryDropDown = By.xpath("//*[@id='smsInviteForm']/div[1]/div[2]/div[1]/div[1]/div/div/div/div[2]");
	By smsCountryDropDown = By.xpath("//*[@class=\"allow-dropdown separate-dial-code iti-sdc-2 intl-tel-input\"]");
	
	By smsCountry = By.xpath("//*[text()=\"India (भारत)\"]]");
//	By smsCountry = By.xpath("//*[@id=\"invite-sms\"]/div/div[1]/div[2]/div/div/div/ul/li[80]/span[2]");
	
	By smsNumber = By.xpath("//input[@id='numberInput']");
	By smsInviteAndJoinButton = By.xpath("//button[@id='messageActionButton']");
	
	By smsInviteButton = By.xpath("//div[@class='guest-invite-footer']//div[2]");
	By smsSendLink = By.id("sendLinkSMS");

	By inviteWaTab = By.xpath("//*[@ng-click='getInviteType(supportConst.WhatsApp)']");
	By waCountryDropDown = By.xpath("//*[@id='whatsappInviteForm']/div[1]/div[2]/div[1]/div[1]/div/div/div/div[3]");
	By waCountry = By.xpath("//*[@id='iti-1__country-listbox']/li[@data-country-code='in']");
	By waNumber = By.name("whatsAppNum");
	By waInviteAndJoinButton = By.id("inviteAndJoinBtnWhatsApp");
	By waInviteButton = By.id("inviteBtnWhatsApp");
	By waSendLink = By.id("sendLinkWhatsApp");

	By inviteMoreTab = By.xpath("//button[@id='sendcodetabnav']");
	By invitePopUpCloseButton = By.xpath("//button[@class='btn-close']");
	
	By inviteEmailTab = By.xpath("//button[@id='invite-email-tab']");
	By emailField = By.xpath("//*[@id='emailInput']");
	By emailInviteAndJoinButton = By.id("//button[normalize-space()='Invite and Join']");
	By emailInviteButton = By.xpath("//button[normalize-space()='Invite and Join']");
	By emailSendLink = By.id("inviteAndJoinBtnEMAIL");

	By inviteOtherTab = By.xpath("//button[@id='invite-other-tab']");
	By inviteOtherTabCopyInvitation = By.xpath("//h4[normalize-space()='Copy invitation']");
	By inviteOtherTabCopySessionCode = By.xpath("//h4[normalize-space()='Copy session code']");
	By inviteOtherTabCopyLinkToShare = By.xpath("//h4[normalize-space()='Copy link to share']");

	By wholeShowMeScreen = By.xpath("/html/body/div[3]/div[6]/div[1]/div[2]/div/div/div/div[3]/div/div[4]");
	By sessionTimer = By.xpath("//*[@class='btn topbar-btn open-info-sidebar-button']");

	By showMeDisconnectSession = By.xpath("//button[@data-testid='endCallBtn']");
	By homescreenButtonSessionEnd = By.xpath("//button[@data-testid='homeBtn']");
	By AgentHomeScreen_FromSessionEnd = By.xpath("//button[@data-testid='homeBtn']");

	// By showMeChatButton = By.id("tabbar-chat-li");
	By showMeChatButton = By.xpath("//button[@class='call-action-btn open-sidebar-button']");
	By showMeChatButtonSmall = By.xpath("//*[@id='languageContainer']/div/div/button");
	By showMeChatBox = By.xpath("//*[@id='chatList']/div");
	By showMeChatTextBox = By.xpath("//textarea[@class='swme-form-control custom-scroll-thin']");
	By showMeChatSendButton = By.xpath("//button[@class='btn send-button']");
	By showMeParticipants = By.xpath("//*[@id='bottom-tabbarmenu']/li[18]");
	By showMeMuteButton = By.id("audioButton");
	By showMeVideoButton = By.xpath("//button[@data-testid='video-button']");

	By showMeTakePhotoButton = By.id("take-photo-button");
	By showMeLivePointerButton = By.xpath("//*[@id='bottom-tabbarmenu']/li[7]/div/button");

	By showMeScreenShareButton = By.xpath("//button[.//span[contains(@class,'icon-share-screen')]]");

	public By showMeBottomToolBar = By.id("bottom-tabbarmenu");

	By cannotStartVideoPopUp = By.xpath("/html/body/div[3]/div[31]/div/div");
	By cannotStartVideoPopUpHeader = By.xpath("/html/body/div[3]/div[31]/div/div/div");
	By cannotStartVideoPopUpOkButton = By.xpath("/html/body/div[3]/div[31]/div/div/div[3]/div/a[2]/div");
	By cannotStartVideoPopUpCallSettingsbutton = By.xpath("/html/body/div[3]/div[31]/div/div/div[3]/div/a[1]/div");
	By showMeScreenShareIgnore = By.xpath("//button[normalize-space(text())='Ignore']");
	By showMeScreenShareStopScreenShare = By.xpath("//*[@id='div-ui-container']/div[4]/div/div/div[2]/div[1]");

	By showMeSuccessfulUploadToast = By.id("localUploadLogs");

	By showMeShareYourScreenStopVideoPopUp = By.xpath("//div[@class='modal-dialog modal-dialog-centered']");
	By showMeShareYourScreenStopVideoPopUpYesButton = By.xpath("//button[@class='btn default-btn-primary']");
	By showMeShareYourScreenStopVideoPopUpNoButton = By.xpath("//button[@class='btn default-btn-link']");

	By showMeShareYourVideoStopScreenShare = By.xpath("//*[@class='modal-dialog modal-dialog-centered']");
	By showMeShareYourVideoStopScreenShareYesButton = By.xpath("//*[@class='btn default-btn-primary']");
	By showMeShareYourVideoStopScreenShareNoButton = By.xpath("//*[@class='btn default-btn-link']");

	By showMeUploadButton = By.xpath("//*[contains(text(),'Upload')]");
	By showMeUploadFromDeviceButton = By.xpath("//button[.//span[text()='From Device']]");
	By showMeUploadFromCameraButton = By.xpath("//button[.//span[text()='From Camera']]");
	By showMeUploadCameraImageButton = By.xpath("//*[@id='multipleCapture']");
	By showMeUploadNextButton = By.xpath("//button[contains(@class,'camera-next-btn')]//span[text()='Next']");
	By showMeUploadMarkUpAddCaption = By.xpath("//*[@id='upload-image-caption']");
	By showMeUploadMarkUpAddedImage = By.xpath("//*[@id='upload-image-markup']/div[4]/div[1]/div[1]/div");
	By showMeUploadMarkUpImageXIcon = By
			.xpath("//*[@id='upload-image-markup']/div[4]/div[1]/div[1]/div/div[2]/button/span");
	By showMeUploadMarkUpPlusIcon = By.xpath("//*[@id='upload-image-markup']/div[4]/div[1]/div[2]/div/button");
	By showMeUploadMarkUpUploadButton = By.xpath("//button[@class='btn btn-primary text-nowrap']");
	By showMeUploadMarkUpDoneButton = By.xpath("//button[.//span[text()='Done']]");

	By showMeMarkUpButton = By.xpath("//button[.//span[text()='Markup']]");
	By showMeMarkUpScreen = By.xpath("//*[@id='docbody']/div[2]");
	By showMeMarkUpArrow = By.xpath("//button[.//span[normalize-space(text())='Arrow']]");
	By showMeMarkUpRect = By.xpath("//button[.//span[normalize-space(text())='Rect']]");
	By showMeMarkUpPen = By.xpath("//button[.//span[normalize-space(text())='Mask']]");
	By showMeMarkUpText = By.xpath("//button[.//span[normalize-space(text())='Text']]");
	By showMeMarkUpMask = By.xpath("//button[.//span[normalize-space(text())='Mask']]");
	By showMeMarkUpImage = By.xpath("//canvas[@id='markup-outer-canvas']");
	By showMeMarkUpDownload = By.xpath("//button[@id='save-markup-button']");
	By showMeMarkUpDeleteButton = By.xpath("//*[@id='docbody']/div[2]/div/ul[1]/li");
	By showMeMarkUpUndoButton = By.xpath("//*[@id='docbody']/div[2]/div/ul[2]/li[1]");
	By showMeMarkUpRedoButton = By.xpath("//*[@id='docbody']/div[2]/div/ul[2]/li[2]");
	By showMeMarkUpDisconnect = By.xpath("//button[.//span[text()='Exit']]");

	By showMeUploadMarkUpArrow = By.xpath("//button[.//span[text()='Arrow']]");
	By showMeUploadMarkUpRect = By.xpath("//button[.//span[text()='Rect']]");
	By showMeUploadMarkUpPen = By.xpath("//button[.//span[text()='Draw']]");
	By showMeUploadMarkUpText = By.xpath("//button[.//span[text()='Text']]");
	By showMeUploadMarkUpMask = By.xpath("//button[.//span[text()='Mask']]");
	By showMeUploadMarkUpImage = By.xpath("//*[@id='multiMarkupCanvas']");
	By showMeUploadMarkUpDeleteButton = By.xpath("//*[@id='upload-image-markup']/div[3]/div/ul/li[1]");
	By showMeUploadMarkUpUndoButton = By.xpath("//*[@id='upload-image-markup']/div[3]/div/ul/li[2]");
	By showMeUploadMarkUpRedoButton = By.xpath("//*[@id='upload-image-markup']/div[3]/div/ul/li[3]");

	By googleSearch = By.xpath("/html/body/div[1]/div[3]/form/div[1]/div[1]/div[1]/div/div[2]/input");


//	By newSessionButton = By.xpath("//*[@id=\"root\"]/div[4]/div[2]/div/div/div/div/button");
//	By referenceField = By.xpath("//input[@placeholder='Add Title/Reference']");
//	By enterSessionDetailsNextButton = By.xpath("//*[@id='kt_modal_10']/div/div/form/div[2]/button");
//
//	By copyGuestURL = By.xpath("//*[@id='chat-details']/div/div[1]/div[2]/div[2]/ul/li[1]/a/span[2]");
//	By joinSessionAgentSide = By.xpath("//*[@id='chat-details']/div/div[2]/a[1]/div[1]");
//
//	By inviteSmsTab = By.xpath("//*[@ng-click='getInviteType(supportConst.SMS)']");
//	By smsCountryDropDown = By.xpath("//*[@id='smsInviteForm']/div[1]/div[2]/div[1]/div[1]/div/div/div/div[2]");
//	By smsCountry = By.xpath("//*[@id='iti-0__country-listbox']/li[@data-country-code='in']");
//	By smsNumber = By.name("smsnum");
//	By smsInviteAndJoinButton = By.xpath("//*[@id='inviteAndJoinBtnSMS']");
//	By smsInviteButton = By.xpath("//*[@id='inviteBtnSMS']");
//	By smsSendLink = By.id("sendLinkSMS");
//
//	By inviteWaTab = By.xpath("//*[@ng-click='getInviteType(supportConst.WhatsApp)']");
//	By waCountryDropDown = By.xpath("//*[@id='whatsappInviteForm']/div[1]/div[2]/div[1]/div[1]/div/div/div/div[3]");
//	By waCountry = By.xpath("//*[@id='iti-1__country-listbox']/li[@data-country-code='in']");
//	By waNumber = By.name("whatsAppNum");
//	By waInviteAndJoinButton = By.id("inviteAndJoinBtnWhatsApp");
//	By waInviteButton = By.id("inviteBtnWhatsApp");
//	By waSendLink = By.id("sendLinkWhatsApp");
//
//	By inviteMoreTab = By.xpath("//*[@id='tabfocus']");
//	By invitePopUpCloseButton = By.className("close-sesstion");
//
//	By inviteEmailTab = By.linkText("Invite by Email");
//	By emailField = By.name("userinvemail");
//	By emailInviteAndJoinButton = By.id("inviteAndJoinBtnEMAIL");
//	By emailInviteButton = By.id("inviteBtnEMAIL");
//	By emailSendLink = By.id("inviteAndJoinBtnEMAIL");
//
//	By inviteOtherTab = By.linkText("Other");
//	By inviteOtherTabCopyInvitation = By.xpath("//*[@id='invitationMsg']/p");
//	By inviteOtherTabCopySessionCode = By.xpath("//*[@id='invitationCode']/p");
//	By inviteOtherTabCopyLinkToShare = By.xpath("//*[@id='invitationLink']/p");
//
//	By wholeShowMeScreen = By.xpath("/html/body/div[3]/div[6]/div[1]/div[2]/div/div/div/div[3]/div/div[4]");
//	By sessionTimer = By.xpath("//*[@id='meetingInfoIcon']/div[2]/button");
//
//	By showMeDisconnectSession = By.id("endcallbtn");
//	By homescreenButtonSessionEnd = By
//			.xpath("/html/body/div[3]/div[4]/div[1]/div/div/div/div/form/div[2]/div[1]/button[2]");
//
//	// By showMeChatButton = By.id("tabbar-chat-li");
//	By showMeChatButton = By.xpath("//*[@id='tabbar-chat-li']");
//	By showMeChatButtonSmall = By.xpath("//*[@id='languageContainer']/div/div/button");
//	By showMeChatBox = By.xpath("//*[@id='chatList']/div");
//	By showMeChatTextBox = By.id("chatMessage");
//	By showMeChatSendButton = By.xpath("//*[@id='chatForm']/div/button");
//	By showMeParticipants = By.xpath("//*[@id='bottom-tabbarmenu']/li[18]");
//	By showMeMuteButton = By.id("audioButton");
//	By showMeVideoButton = By.xpath("//*[@id='bottom-tabbarmenu']/li[4]");
//
//	By showMeTakePhotoButton = By.id("savePhotoBtn");
//	By showMeLivePointerButton = By.xpath("//*[@id='bottom-tabbarmenu']/li[7]/div/button");
//
//	By showMeScreenShareButton = By.xpath("/html/body/div[3]/div[5]/ul/li[5]/div/button");
//
//	public By showMeBottomToolBar = By.id("bottom-tabbarmenu");
//
//	By cannotStartVideoPopUp = By.xpath("/html/body/div[3]/div[31]/div/div");
//	By cannotStartVideoPopUpHeader = By.xpath("/html/body/div[3]/div[31]/div/div/div");
//	By cannotStartVideoPopUpOkButton = By.xpath("/html/body/div[3]/div[31]/div/div/div[3]/div/a[2]/div");
//	By cannotStartVideoPopUpCallSettingsbutton = By.xpath("/html/body/div[3]/div[31]/div/div/div[3]/div/a[1]/div");
//	// By showMeScreenShareIgnore =
//	// By.xpath("//*[@id='div-ui-container']/div[4]/div/div/div[2]/div[2]");
//	By showMeScreenShareIgnore = By.xpath("//*[@id='main']/div[4]/div[2]/div/div/div[2]/div[2]/button");
//	By showMeScreenShareStopScreenShare = By.xpath("//*[@id='div-ui-container']/div[4]/div/div/div[2]/div[1]");
//
//	By showMeSuccessfulUploadToast = By.id("localUploadLogs");
//
//	By showMeShareYourScreenStopVideoPopUp = By.xpath("/html/body/div[3]/div[22]/div/div");
//	By showMeShareYourScreenStopVideoPopUpYesButton = By.xpath("/html/body/div[3]/div[22]/div/div/div[3]/button[2]");
//	By showMeShareYourScreenStopVideoPopUpNoButton = By.xpath("/html/body/div[3]/div[22]/div/div/div[3]/button[1]");
//
//	By showMeShareYourVideoStopScreenShare = By.xpath("/html/body/div[3]/div[13]/div/div/div[1]");
//	By showMeShareYourVideoStopScreenShareYesButton = By.xpath("/html/body/div[3]/div[13]/div/div/div[3]/button[2]");
//	By showMeShareYourVideoStopScreenShareNoButton = By.xpath("/html/body/div[3]/div[13]/div/div/div[3]/button[1]");
//
//	By showMeUploadButton = By.xpath("//*[contains(text(),'Upload')]");
//	By showMeUploadFromDeviceButton = By.xpath("//*[@id='image-drag-drop-div']/label/div[2]/div[1]/div/span");
//	By showMeUploadFromCameraButton = By.xpath("//*[@id='image-drag-drop-div']/label/div[2]/div[2]");
//	By showMeUploadCameraImageButton = By.xpath("//*[@id='multipleCapture']");
//	By showMeUploadNextButton = By.xpath("/html/body/div[3]/div[6]/div[2]/div[2]/div/div[3]/div[2]/div/button");
//	By showMeUploadMarkUpAddCaption = By.xpath("//*[@id='upload-image-caption']");
//	By showMeUploadMarkUpAddedImage = By.xpath("//*[@id='upload-image-markup']/div[4]/div[1]/div[1]/div");
//	By showMeUploadMarkUpImageXIcon = By
//			.xpath("//*[@id='upload-image-markup']/div[4]/div[1]/div[1]/div/div[2]/button/span");
//	By showMeUploadMarkUpPlusIcon = By.xpath("//*[@id='upload-image-markup']/div[4]/div[1]/div[2]/div/button");
//	By showMeUploadMarkUpUploadButton = By.xpath("//*[@id='upload-image-markup']/div[4]/div[2]/button");
//	By showMeUploadMarkUpDoneButton = By
//			.xpath("/html/body/div[3]/div[6]/div[2]/div[7]/div/div/div[3]/div[2]/div[2]/button");
//
//	By showMeMarkUpButton = By.xpath("//div[contains(text(),'Markup')]");
//	By showMeMarkUpScreen = By.xpath("//*[@id='docbody']/div[2]");
//	By showMeMarkUpArrow = By.xpath("//*[@id='docbody']/div[2]/div/ul[3]/li[1]");
//	By showMeMarkUpRect = By.xpath("//*[@id='docbody']/div[2]/div/ul[3]/li[2]");
//	By showMeMarkUpPen = By.xpath("//*[@id='docbody']/div[2]/div/ul[3]/li[3]");
//	By showMeMarkUpText = By.xpath("//*[@id='docbody']/div[2]/div/ul[3]/li[4]");
//	By showMeMarkUpMask = By.xpath("//*[@id='docbody']/div[2]/div/ul[3]/li[5]");
//	By showMeMarkUpImage = By.xpath("//*[@id='outcanvas_container']/div/canvas[2]");
//	By showMeMarkUpDownload = By.xpath("//*[@id='liContainer']/li[1]");
//	By showMeMarkUpDeleteButton = By.xpath("//*[@id='docbody']/div[2]/div/ul[1]/li");
//	By showMeMarkUpUndoButton = By.xpath("//*[@id='docbody']/div[2]/div/ul[2]/li[1]");
//	By showMeMarkUpRedoButton = By.xpath("//*[@id='docbody']/div[2]/div/ul[2]/li[2]");
//	By showMeMarkUpDisconnect = By.xpath("//*[@id='liContainer']/li[2]/button");
//
//	By showMeUploadMarkUpArrow = By.xpath("//*[@id='upload-image-markup']/div[3]/div/ul/li[5]");
//	By showMeUploadMarkUpRect = By.xpath("//*[@id='upload-image-markup']/div[3]/div/ul/li[6]");
//	By showMeUploadMarkUpPen = By.xpath("//*[@id='upload-image-markup']/div[3]/div/ul/li[7]");
//	By showMeUploadMarkUpText = By.xpath("//*[@id='upload-image-markup']/div[3]/div/ul/li[8]");
//	By showMeUploadMarkUpMask = By.xpath("//*[@id='upload-image-markup']/div[3]/div/ul/li[9]");
//	By showMeUploadMarkUpImage = By.xpath("//*[@id='multiMarkupCanvas']");
//	By showMeUploadMarkUpDeleteButton = By.xpath("//*[@id='upload-image-markup']/div[3]/div/ul/li[1]");
//	By showMeUploadMarkUpUndoButton = By.xpath("//*[@id='upload-image-markup']/div[3]/div/ul/li[2]");
//	By showMeUploadMarkUpRedoButton = By.xpath("//*[@id='upload-image-markup']/div[3]/div/ul/li[3]");
//
//	By googleSearch = By.xpath("/html/body/div[1]/div[3]/form/div[1]/div[1]/div[1]/div/div[2]/input");

	public ShowMePage(WebDriver driver) {
		// TODO Auto-generated constructor stub

		this.driver = driver;
	}

	public WebElement getNewSessionButton() {
		return driver.findElement(newSessionButton);
	}

	public WebElement getReferenceField() {
		return driver.findElement(referenceField);
	}

	public WebElement getEnterSessionDetailsNextButton() {
		return driver.findElement(enterSessionDetailsNextButton);
	}

	public WebElement getCopyGuestURL() {
		return driver.findElement(copyGuestURL);
	}

	public WebElement getJoinSessionAgentSide() {
		return driver.findElement(joinSessionAgentSide);
	}

	public WebElement getInviteSmsTab() {
		return driver.findElement(inviteSmsTab);
	}

	public WebElement getSmsCountryDropDown() {
		return driver.findElement(smsCountryDropDown);
	}

	public WebElement getSmsCountry() {
		return driver.findElement(smsCountry);
	}

	public WebElement getSmsNumber() {
		return driver.findElement(smsNumber);
	}

	public WebElement getSmsInviteAndJoinButton() {
		return driver.findElement(smsInviteAndJoinButton);
	}

	public WebElement getSmsInviteButton() {
		return driver.findElement(smsInviteButton);
	}

	public WebElement getSmsSendLink() {
		return driver.findElement(smsSendLink);
	}

	public WebElement getInviteWaTab() {
		return driver.findElement(inviteWaTab);
	}

	public WebElement getWaCountryDropDown() {
		return driver.findElement(waCountryDropDown);
	}

	public WebElement getWaCountry() {
		return driver.findElement(waCountry);
	}

	public WebElement getWaNumber() {
		return driver.findElement(waNumber);
	}

	public WebElement getWaInviteAndJoinButton() {
		return driver.findElement(waInviteAndJoinButton);
	}

	public WebElement getWaInviteButton() {
		return driver.findElement(waInviteButton);
	}

	public WebElement getWaSendLink() {
		return driver.findElement(waSendLink);
	}

	public WebElement getInviteMoreTab() {
		return driver.findElement(inviteMoreTab);
	}

	public WebElement getInvitePopUpCloseButton() {
		return driver.findElement(invitePopUpCloseButton);
	}

	public WebElement getInviteEmailTab() {
		return driver.findElement(inviteEmailTab);
	}

	public WebElement getEmailField() {
		return driver.findElement(emailField);
	}

	public WebElement getEmailInviteAndJoinButton() {
		return driver.findElement(emailInviteAndJoinButton);
	}

	public WebElement getEmailInviteButton() {
		return driver.findElement(emailInviteButton);
	}

	public WebElement getEmailSendLink() {
		return driver.findElement(emailSendLink);
	}

	public WebElement getInviteOtherTab() {
		return driver.findElement(inviteOtherTab);
	}

	public WebElement getInviteOtherTabCopyInvitation() {
		return driver.findElement(inviteOtherTabCopyInvitation);
	}

	public WebElement getInviteOtherTabCopySessionCode() {
		return driver.findElement(inviteOtherTabCopySessionCode);
	}

	public WebElement getInviteOtherTabCopyLinkToShare() {
		return driver.findElement(inviteOtherTabCopyLinkToShare);
	}

	public WebElement getShowMeDisconnectSession() {
		return driver.findElement(showMeDisconnectSession);
	}

	public WebElement getWholeShowMeScreen() {
		return driver.findElement(wholeShowMeScreen);
	}

	public WebElement getSessionTimer() {
		return driver.findElement(sessionTimer);
	}

	public WebElement getHomescreenButtonSessionEnd() {
		return driver.findElement(homescreenButtonSessionEnd);
	}
	public WebElement getHomescreenButtonAgent_AfterSessionEnd() {
		return driver.findElement(AgentHomeScreen_FromSessionEnd);
	}
	public WebElement getShowMeChatButton() {
		return driver.findElement(showMeChatButton);
	}

	public WebElement getShowMeChatButtonSmall() {
		return driver.findElement(showMeChatButtonSmall);
	}

	public WebElement getShowMeChatBox() {
		return driver.findElement(showMeChatBox);
	}

	public WebElement getShowMeChatTextBox() {
		return driver.findElement(showMeChatTextBox);
	}

	public WebElement getShowMeChatSendButton() {
		return driver.findElement(showMeChatSendButton);
	}

	public WebElement getShowMeMuteButton() {
		return driver.findElement(showMeMuteButton);
	}

	public WebElement getShowMeVideoButton() {
		return driver.findElement(showMeVideoButton);
	}

	public WebElement getShowMeScreenShareButton() {
		return driver.findElement(showMeScreenShareButton);
	}

	public WebElement getShowMeTakePhotoButton() {
		return driver.findElement(showMeTakePhotoButton);
	}

	public WebElement getShowMeLivePointerButton() {
		return driver.findElement(showMeLivePointerButton);
	}

	public WebElement getShowMeBottomToolBar() {
		return driver.findElement(showMeBottomToolBar);
	}

	public WebElement getCannotStartVideoPopUp() {
		return driver.findElement(cannotStartVideoPopUp);
	}

	public WebElement getCannotStartVideoPopUpHeader() {
		return driver.findElement(cannotStartVideoPopUpHeader);
	}

	public WebElement getCannotStartVideoPopUpOkButton() {
		return driver.findElement(cannotStartVideoPopUpOkButton);
	}

	public WebElement getCannotStartVideoPopUpCallSettingsbutton() {
		return driver.findElement(cannotStartVideoPopUpCallSettingsbutton);
	}

	public WebElement getShowMeScreenShareIgnore() {
		return driver.findElement(showMeScreenShareIgnore);
	}

	public WebElement getShowMeScreenShareStopScreenShare() {
		return driver.findElement(showMeScreenShareStopScreenShare);
	}

	public WebElement getShowMeSuccessfulUploadToast() {
		return driver.findElement(showMeSuccessfulUploadToast);
	}

	public WebElement getShowMeShareYourScreenStopVideoPopUp() {
		return driver.findElement(showMeShareYourScreenStopVideoPopUp);
	}

	public WebElement getShowMeShareYourScreenStopVideoPopUpYesButton() {
		return driver.findElement(showMeShareYourScreenStopVideoPopUpYesButton);
	}

	public WebElement getShowMeShareYourScreenStopVideoPopUpNoButton() {
		return driver.findElement(showMeShareYourScreenStopVideoPopUpNoButton);
	}

	public WebElement getShowMeShareYourVideoStopScreenShare() {
		return driver.findElement(showMeShareYourVideoStopScreenShare);
	}

	public WebElement getShowMeShareYourVideoStopScreenShareYesButton() {
		return driver.findElement(showMeShareYourVideoStopScreenShareYesButton);
	}

	public WebElement getShowMeShareYourVideoStopScreenShareNoButton() {
		return driver.findElement(showMeShareYourVideoStopScreenShareNoButton);
	}

	public WebElement getShowMeUploadButton() {
		return driver.findElement(showMeUploadButton);
	}

	public WebElement getShowMeUploadFromDeviceButton() {
		return driver.findElement(showMeUploadFromDeviceButton);
	}

	public WebElement getShowMeUploadFromCameraButton() {
		return driver.findElement(showMeUploadFromCameraButton);
	}

	public WebElement getShowMeUploadCameraImageButton() {
		return driver.findElement(showMeUploadCameraImageButton);
	}

	public WebElement getShowMeUploadNextButton() {
		return driver.findElement(showMeUploadNextButton);
	}

	public WebElement getShowMeUploadMarkUpAddCaption() {
		return driver.findElement(showMeUploadMarkUpAddCaption);
	}

	public WebElement getShowMeUploadMarkUpAddedImage() {
		return driver.findElement(showMeUploadMarkUpAddedImage);
	}

	public WebElement getShowMeUploadMarkUpImageXIcon() {
		return driver.findElement(showMeUploadMarkUpImageXIcon);
	}

	public WebElement getShowMeUploadMarkUpPlusIcon() {
		return driver.findElement(showMeUploadMarkUpPlusIcon);
	}

	public WebElement getShowMeUploadMarkUpUploadButton() {
		return driver.findElement(showMeUploadMarkUpUploadButton);
	}

	public WebElement getShowMeUploadMarkUpDoneButton() {
		return driver.findElement(showMeUploadMarkUpDoneButton);
	}

	public WebElement getShowMeMarkUpButton() {
		return driver.findElement(showMeMarkUpButton);
	}

	public WebElement getShowMeMarkUpScreen() {
		return driver.findElement(showMeMarkUpScreen);
	}

	public WebElement getShowMeMarkUpArrow() {
		return driver.findElement(showMeMarkUpArrow);
	}

	public WebElement getShowMeMarkUpRect() {
		return driver.findElement(showMeMarkUpRect);
	}

	public WebElement getShowMeMarkUpPen() {
		return driver.findElement(showMeMarkUpPen);
	}

	public WebElement getShowMeMarkUpText() {
		return driver.findElement(showMeMarkUpText);
	}

	public WebElement getShowMeMarkUpMask() {
		return driver.findElement(showMeMarkUpMask);
	}

	public WebElement getShowMeMarkUpImage() {
		return driver.findElement(showMeMarkUpImage);
	}

	public WebElement getShowMeMarkUpDisconnect() {
		return driver.findElement(showMeMarkUpDisconnect);
	}

	public WebElement getShowMeMarkUpDownload() {
		return driver.findElement(showMeMarkUpDownload);
	}

	public WebElement getShowMeMarkUpDeleteButton() {
		return driver.findElement(showMeMarkUpDeleteButton);
	}

	public WebElement getshowMeMarkUpUndoButton() {
		return driver.findElement(showMeMarkUpUndoButton);
	}

	public WebElement getShowMeMarkUpRedoButton() {
		return driver.findElement(showMeMarkUpRedoButton);
	}

	public WebElement getShowMeUploadMarkUpArrow() {
		return driver.findElement(showMeUploadMarkUpArrow);
	}

	public WebElement getShowMeUploadMarkUpRect() {
		return driver.findElement(showMeUploadMarkUpRect);
	}

	public WebElement getShowMeUploadMarkUpPen() {
		return driver.findElement(showMeUploadMarkUpPen);
	}

	public WebElement getShowMeUploadMarkUpText() {
		return driver.findElement(showMeUploadMarkUpText);
	}

	public WebElement getShowMeUploadMarkUpMask() {
		return driver.findElement(showMeUploadMarkUpMask);
	}

	public WebElement getShowMeUploadMarkUpImage() {
		return driver.findElement(showMeUploadMarkUpImage);
	}

	public WebElement getShowMeUploadMarkUpDeleteButton() {
		return driver.findElement(showMeUploadMarkUpDeleteButton);
	}

	public WebElement getShowMeUploadMarkUpUndoButton() {
		return driver.findElement(showMeUploadMarkUpUndoButton);
	}

	public WebElement getShowMeUploadMarkUpRedoButton() {
		return driver.findElement(showMeUploadMarkUpRedoButton);
	}

	public WebElement getGoogleSearch() {
		return driver.findElement(googleSearch);
	}

}
