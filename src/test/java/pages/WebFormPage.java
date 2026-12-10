package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;
import org.junit.jupiter.api.Test;

public class WebFormPage extends BasePage {

    private final Locator textInput;
    private final Locator passwordInput;
    private final Locator textArea;
    private final Locator disabledInput;

    public WebFormPage(Page page){
        super(page);
        this.textInput = page.locator("#my-text-id");
        this.passwordInput = page.locator("input[name='my-password']");
        this.textArea = page.locator("textarea[name='my-textarea']");
        this.disabledInput = page.locator("input[name='my-disabled']");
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
    public WebFormPage enterPassword(String password) {
        passwordInput.fill(password);
        return this;
    }

    public Locator passwordInput() {
        return passwordInput;
    }

    @Step("Enter text into textarea")
    public WebFormPage enterTextArea(String text) {
        textArea.fill(text);
        return this;
    }

    public Locator textArea() {
        return textArea;
    }

    public Locator disabledInput() {
        return disabledInput;
    }
}
