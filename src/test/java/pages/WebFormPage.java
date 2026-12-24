package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;
import io.qameta.allure.Step;

import java.nio.file.Path;

public class WebFormPage extends BasePage {

    private final Locator textInput;
    private final Locator passwordInput;
    private final Locator textArea;
    private final Locator disabledInput;
    private final Locator readOnlyInput;
    private final Locator dropDownSelect;
    private final Locator selectedOption;
    private final Locator dataListInput;
    private final Locator dataListOptions;
    private final Locator fileInput;
    private final Locator submitButton;
    private final Locator receivedMessage;
    private final Locator checkedCheckbox;
    private final Locator uncheckedCheckbox;
    private final Locator checkedRadioButton;
    private final Locator uncheckedRadioButton;
    private final Locator colorPicker;
    private final Locator datePicker;

    public WebFormPage(Page page){
        super(page);
        this.textInput = page.locator("#my-text-id");
        this.passwordInput = page.locator("input[name='my-password']");
        this.textArea = page.locator("textarea[name='my-textarea']");
        this.disabledInput = page.locator("input[name='my-disabled']");
        this.readOnlyInput = page.locator("input[name='my-readonly']");
        this.dropDownSelect = page.locator("select[name='my-select']");
        this.selectedOption = dropDownSelect.locator("option:checked");
        this.dataListInput = page.locator("input[name='my-datalist']");
        this.dataListOptions = page.locator("datalist option");
        this.fileInput = page.locator("input[type='file']");
        this.submitButton = page.locator("button[type='submit']");
        this.receivedMessage = page.getByText("Received!");
        this.checkedCheckbox = page.locator("#my-check-1");
        this.uncheckedCheckbox = page.locator("#my-check-2");
        this.checkedRadioButton = page.locator("#my-radio-1");
        this.uncheckedRadioButton = page.locator("#my-radio-2");
        this.colorPicker = page.locator("input[name='my-colors']");
        this.datePicker = page.locator("input[name='my-date']");
    }

    @Step("Fill text into text input: {text}")
    public WebFormPage fillText(String text) {
        textInput.fill(text);
        return this;
    }

    public Locator textInput() {
        return textInput;
    }

    @Step("Enter password: {password}")
    public WebFormPage fillPassword(String password) {
        passwordInput.fill(password);
        return this;
    }

    public Locator passwordInput() {
        return passwordInput;
    }

    @Step("Enter text into textarea")
    public WebFormPage fillTextArea(String text) {
        textArea.fill(text);
        return this;
    }

    public Locator textArea() {
        return textArea;
    }

    public Locator disabledInput() {
        return disabledInput;
    }

    public Locator readOnlyInput() {
        return readOnlyInput;
    }

    @Step("Select dropdown option: {label}")
    public WebFormPage selectOptionByLabel(String label) {
        dropDownSelect.selectOption(new SelectOption().setLabel(label));
        return this;
    }

    public Locator dropDown() {
        return dropDownSelect;
    }

    public Locator selectedDropDownOption() {
        return selectedOption;
    }

    @Step("Enter value into datalist input: {value}")
    public WebFormPage fillDataList(String value) {
        dataListInput.fill(value);
        return this;
    }

    public Locator dataListOption(int index) {
        return dataListOptions.nth(index);
    }

    public Locator dataListInput() {
        return dataListInput;
    }

    @Step("Upload file: {file}")
    public WebFormPage uploadFile(Path file) {
        fileInput.setInputFiles(file);
        return this;
    }

    @Step("Submit the form")
    public WebFormPage submit() {
        submitButton.click();
        return this;
    }

    public Locator receivedMessage() {
        return receivedMessage;
    }

    public Locator checkedCheckbox() {
        return checkedCheckbox;
    }

    public Locator uncheckedCheckbox() {
        return uncheckedCheckbox;
    }

    public Locator checkedRadioButton() {
        return checkedRadioButton;
    }

    public Locator uncheckedRadioButton() {
        return uncheckedRadioButton;
    }

    @Step("Pick color: {hexColor}")
    public WebFormPage pickColor(String hexColor) {
        colorPicker.fill(hexColor);
        return this;
    }

    public Locator colorPicker() {
        return colorPicker;
    }

    @Step("Pick date: {date}")
    public WebFormPage pickDate(String date) {
        datePicker.fill(date);
        return this;
    }

    public Locator datePicker() {
        return datePicker;
    }
}
