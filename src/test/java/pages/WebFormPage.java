package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;

public class WebFormPage extends BasePage {

    private final Locator textInput;
    private final Locator passwordInput;
    private final Locator textArea;
    private final Locator disabledInput;
    private final Locator readOnlyInput;

    public WebFormPage(Page page){
        super(page);
        this.textInput = page.locator("#my-text-id");
        this.passwordInput = page.locator("input[name='my-password']");
        this.textArea = page.locator("textarea[name='my-textarea']");
        this.disabledInput = page.locator("input[name='my-disabled']");
        this.readOnlyInput = page.locator("input[name='my-readonly']");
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
}
