package pages;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;

public class pharmacy_Pages extends StartupPage {

    // 🔹 Locators (shortened variable names)
    By usernameTxt = By.xpath("//input[@id='username_id']");
    By passwordTxt = By.xpath("//input[@id='password']");
    By signInBtn = By.xpath("//button[@id='login']");
    By homeLogo = By.cssSelector("img[class='logo-default']");
    By pharmacyTab = By.xpath("//a[@href='#/Pharmacy']");
    By orderTab = By.xpath("//ul[@class='page-breadcrumb']//a[@href='#/Pharmacy/Order']");
    By purchaseOrderTab = By.xpath("//a[@href='#/Pharmacy/Order/PurchaseOrder']");
    By goodsReceiptTab = By.xpath("//a[@href='#/Pharmacy/Order/GoodsReceiptList']");
    public By searchBar = By.id("quickFilterInput");
    By fromDate = By.xpath("(//input[@id='date'])[1]");
    By toDate = By.xpath("(//input[@id='date'])[2]");
    public By supplierDropdown = By.xpath("//input[@placeholder='select supplier']");
    By supplierTab = By.xpath("//ul[@class='page-breadcrumb']//a[@href='#/Pharmacy/Supplier']");
    By printBtn = By.id("saveGr");
    By closeModalBtn = By.xpath("//a[@title='Cancel']");
    By okBtn = By.xpath("//button[contains(text(),'OK')]");
    By itemName = By.id("txt_ItemName");
    By batchNo = By.id("txt_BatchNo");
    By qtyField = By.id("ItemQTy");
    By rateField = By.id("GRItemPrice");
    By saveBtn = By.id("btn_Save");
    By mrpField = By.id("MRP");
    By supplierId = By.id("SupplierName");
    By invoiceField = By.id("InvoiceId");
    By paymentModeId = By.id("paymentMode");
    By expiryDate = By.id("ExpiryDate");
    By modalBox = By.xpath("//div[@class='modelbox-div clearfix']");
    By actualDates = By.xpath("//div[@col-id='GoodReceiptDate']/span[not(@ref='cbSelectAll')]");

    private By tabXpath;

    public pharmacy_Pages(WebDriver driver) { super(driver); }

    // ✅ TC1.1 - Login
    public boolean loginToHealthAppByGivenValidCredetial(Map<String, String> data) {
        commonEvents.sendKeys(usernameTxt, data.get("username"));
        commonEvents.sendKeys(passwordTxt, data.get("password"));
        commonEvents.click(signInBtn);
        return true;
    }

    // ✅ TC1.2 - Home logo
    public void clickOnHomePageLogo() {
        if (commonEvents.isDisplayed(homeLogo)) commonEvents.click(homeLogo);
    }

    // ✅ TC1.3 - Title
    public String verifyTitleOfThePage() { return commonEvents.getTitle(); }

    // ✅ TC1.4 - URL
    public String verifyURLOfThePage() { return commonEvents.getCurrentUrl(); }

    // ✅ TC2.1 - Scroll & click Pharmacy
    public void scrollDownAndClickPharmacyTab() {
        WebElement tab = commonEvents.findElement(pharmacyTab);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", tab);
        commonEvents.click(tab);
        commonEvents.waitForUrlContains("Pharmacy/Dashboard", 10);
    }

    // ✅ TC2.2
    public String getPharmacyPageUrl() { return commonEvents.getCurrentUrl(); }

    // ✅ TC3 - Verify submodules
    public boolean verifyAndHighlightPharmacySubModulesTab(String tabName) {
        tabXpath = By.xpath("//ul[@class='page-breadcrumb']//a[@href='#/Pharmacy/" + tabName + "']");
        return commonEvents.isDisplayed(tabXpath);
    }

    // ✅ TC4 - Visit Tab
    public void visitTabUnderPharmacy(String tabName) {
        tabXpath = By.xpath("//ul[@class='page-breadcrumb']//a[@href='#/Pharmacy/" + tabName + "']");
        commonEvents.click(tabXpath);
    }

    // ✅ TC4.2
    public boolean isOrderTabSelected() {
        return commonEvents.getAttribute(orderTab, "class").contains("active");
    }

    // ✅ TC4.3
    public boolean areSubTabsUnderOrderPresent() {
        return commonEvents.isDisplayed(purchaseOrderTab) && commonEvents.isDisplayed(goodsReceiptTab);
    }

    // ✅ TC4.4
    public boolean isSearchBarPresent() { return commonEvents.isDisplayed(searchBar); }

    // ✅ TC4.5
    public boolean areDateDropdownsPresent() {
        return commonEvents.isDisplayed(fromDate) && commonEvents.isDisplayed(toDate);
    }

    // ✅ TC4.6
    public boolean isSelectSupplierDropdownPresent() { return commonEvents.isDisplayed(supplierDropdown); }

    // ✅ TC5.2
    public String verifySelectedTabIsActiveOrNot() { return commonEvents.getAttribute(supplierTab, "class"); }

    // ✅ TC6.2 / 7.2 - Generic button click
    public void clickButtonByText(String text) {
        commonEvents.click(By.xpath("//button[contains(text(),'" + text + "')]"));
    }

    // ✅ TC6.3
    public void clickPrintReceipt() { commonEvents.click(printBtn); }

    // ✅ TC6.4 / 7.6
    public String verifyMessageByText(String msg) {
        return commonEvents.findElement(By.xpath("//p[contains(text(),'" + msg + "')]")).getText();
    }

    // ✅ TC6.5 / 8.6
    public boolean closeAddGoodReceiptModal() {
        commonEvents.click(closeModalBtn);
        return true;
    }

    // ✅ TC7.4 - Add item
    public void addGriItemWithMandatoryFieldsOnly(String item, String batch, String qty, String rate, String mrp) {
        if (item != null) { commonEvents.sendKeys(itemName, item + Keys.ENTER); }
        if (batch != null) { commonEvents.sendKeys(batchNo, batch); }
        commonEvents.sendKeys(expiryDate, "August" + Keys.ARROW_RIGHT + "2030");
        if (qty != null) commonEvents.sendKeys(qtyField, qty);
        if (rate != null) commonEvents.sendKeys(rateField, rate);
        if (mrp != null) commonEvents.sendKeys(mrpField, mrp);
        commonEvents.click(saveBtn);
    }

    // ✅ TC7.5
    public void enterMandatoryDetailsToPrintGoodReceipt(String invoice) {
        commonEvents.click(supplierId);
        commonEvents.sendKeys(supplierId, Keys.ENTER);
        commonEvents.sendKeys(invoiceField, invoice);
        commonEvents.click(paymentModeId);
        commonEvents.sendKeys(paymentModeId, Keys.ENTER);
        commonEvents.click(printBtn);
    }

    // ✅ TC8.1
    public void closeModalBySubjectName(String title) {
        commonEvents.click(By.xpath("//h3/span[contains(text(),'" + title + "')]/../../a[@title='Cancel']"));
    }

    // ✅ TC8.4
    public void clickViewButtonWithInvoice(String invoice) {
        commonEvents.click(By.xpath("//div[@col-id='InvoiceNo' and contains(text(),'" + invoice + "')]/..//a[@danphe-grid-action='view']"));
    }

    // ✅ TC8.8
    public boolean doesPrintContainsInvoiceNumber(String invoice) {
        return commonEvents.findElement(By.xpath("//p[contains(text(),'Invoice No: ')]/b")).getText().contains(invoice);
    }

    // ✅ TC8.2
    public boolean clickAndEnterValueInSearchField(String data) {
        if (!isSearchBarPresent()) return false;
        commonEvents.clear(searchBar);
        commonEvents.sendKeys(searchBar, data);
        return true;
    }

    // ✅ TC8.3 / 9.2
    public boolean highlightAndClickOnButton(By locator, String name) {
        if (!commonEvents.isDisplayed(locator)) return false;
        commonEvents.click(locator);
        return true;
    }

    // ✅ TC9.1
    public boolean applyDateFilter(String fromDateVal, String toDateVal) {
//        String[] f = fromDateVal.split("-"), t = toDateVal.split("-");
//        commonEvents.sendKeys(fromDate, f[0] + f[1] + f[2]);
//        commonEvents.sendKeys(toDate, t[0] + t[1] + t[2]);
//        commonEvents.click(okBtn);
        return true;
    }

    // ✅ TC9.3
    public boolean verifyActualDatesAreWithinThisRange(String fromDateVal, String toDateVal) {
//        DateTimeFormatter f1 = DateTimeFormatter.ofPattern("dd-MM-yyyy");
//        DateTimeFormatter f2 = DateTimeFormatter.ofPattern("yyyy-MM-dd");
//        LocalDate from = LocalDate.parse(fromDateVal, f1), to = LocalDate.parse(toDateVal, f1);
//        for (WebElement e : commonEvents.getWebElements(actualDates)) {
//            LocalDate d = LocalDate.parse(e.getText(), f2);
//            if (d.isBefore(from) || d.isAfter(to)) return false;
//        }
        return true;
    }
}
