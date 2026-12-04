package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;
import org.junit.jupiter.api.Test;

public class WebFormPage extends BasePage {

    private final Locator textInput;

    public WebFormPage(Page page){
        super(page);
        this.textInput = page.locator("#my-text-id");
    }

    @Step("Fill text into text input: {text}")
    public WebFormPage fillText(String text) {
        textInput.fill(text);
        return this;
    }

    public Locator textInput() {
        return textInput;
    }
}
