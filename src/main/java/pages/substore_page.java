package pages;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class substore_page extends StartupPage {

//		TC-1 Locators
		By getUsernameTextfieldLocator = null;
		By getPasswordTextboxLocator = null;
		By getSignInButtonLocator = null;
		By getDropDownLocater = null;
//		TC-2 Locators
		By getCounterButtonFourth = null;
//		TC-3 Locators
		By getAnchorTagLocatorInventory = null;
		By getModuleSignoutLocator = null;
		By getHoverText = null;
//		TC-4 Locators
		By getAnchorTagLocatorPharmacy = null;
//		TC-5 Locators
		By getSubModuleLocator = null;
//		TC-6 Locators
		By getAnchorTagLocatorStock = null;
		By getAnchorTagLocatorByTextInventoryRequisition = null;
		By getAnchorTagLocatorConsumption = null;
		By getAnchorTagLocatorReports = null;
		By getAnchorTagLocatorPatientConsumption = null;
		By getAnchorTagLocatorReturn = null;

		
	public substore_page(WebDriver driver) {
		super(driver);
	}


	/**
	 * @Test 1.1 : about the method loginToHealthAppByGivenValidCredetial( )
	 * @param : Map<String, String>
	 * @description : fill usernameTextbox & passwordTextbox and click on sign in button
	 * @return : Boolean
	 * @author : Yaksha
	 */
	public boolean loginToHealthAppByGivenValidCredetial(Map<String, String> expectedData) throws Exception {
//		write your logic here
		return false;
	}

	/**
	 * @Test 1.2 about this method scrollDownAndClickSubstoreTab()
	 * @param : null
	 * @description : verify the Substore tab, scroll to it, and click it
	 * @return : boolean
	 * @author : YAKSHA
	 */
	public boolean scrollDownAndClickSubstoreTab() throws Exception {
//		write your logic here
		return false;
	}

	/**
	 * @Test1.3 about this method verifySubstorePageUrl()
	 * @param : null
	 * @description : return the URL of the current page. 
	 * @return : String
	 * @author : YAKSHA
	 */

	public String verifySubstorePageUrl() throws Exception {
//		write your logic here
		return null;
	}

	/**
	 * @Test2 about this method clickFourthCounterIfAvailable( )
	 * @param : null
	 * @description : Clicks Counter modules
	 * @return : Boolean
	 * @throws : YAKSHA
	 */
	public boolean clickFourthCounterIfAvailable() throws Exception {
//		write your logic here
		return false;
	}

	/**
	 * @Test3 about this method verifyModuleSignoutHoverText()
	 * @param substoreExpectedData : Map<String, String> - Contains expected hover
	 *                             text
	 * @description : This method verifies that the hover text on the "Sign Out"
	 *              module matches the expected value.
	 * @return : boolean - true if the hover text matches the expected value, false
	 *         otherwise.
	 * @throws : Exception - if there is an issue finding the hover text or any
	 *           other operation.
	 * @author : YAKSHA
	 */
	public boolean verifyModuleSignoutHoverText(Map<String, String> substoreExpectedData) throws Exception {
//		write your logic here
		return false;
	}

	/**
	 * @Test4 about this method verifySubstoreSubModule()
	 * @param substoreExpectedData : Map<String, String> - A map containing expected
	 *                             substore data, such as URLs or other related
	 *                             information.
	 * @description : This method verifies that the substore module's sub-modules
	 *              (e.g., Inventory, Pharmacy) are visible and interactable.
	 * @return : boolean - true if the sub-modules are visible and clickable, false
	 *         otherwise.
	 * @throws : Exception - if there is an issue finding or interacting with the
	 *           sub-modules.
	 * @author : YAKSHA
	 */
	public boolean verifySubstoreSubModule(Map<String, String> substoreExpectedData) throws Exception {
//		write your logic here
		return false;
	}

	/**
	 * @Test5 about this method subModulePresent()
	 * 
	 * @param moduleName : String - The name of the module to verify.
	 * @description : This method verifies if the specified module's sub-modules are
	 *              present and visible.
	 * @return : boolean - true if the sub-modules are displayed, false otherwise.
	 * @throws : Exception - if there is an issue finding the sub-modules or if no
	 *           elements are found.
	 * @author : YAKSHA
	 */
	public boolean subModulePresentInventory() throws Exception {
//		write your logic here
		return false;
	}

	/**
	 * @Test6 about this method verifyNavigationBetweenSubmodules()
	 * 
	 * @param : null
	 * @description : This method verifies that the user is able to navigate between
	 *              the sub modules.
	 * @return : boolean
	 * @author : YAKSHA
	 */
	public boolean verifyNavigationBetweenSubmodules() throws Exception {
//		write your logic here
		return false;
	}
}
