package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.HomePage;
import pages.WebFormPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class WebFormPageTests extends BaseTest {

    private WebFormPage webFormPage;

    @BeforeEach
    void openWebFormPageFromHomePage(){
        webFormPage = new HomePage(page)
                .openHomePage()
                .openWebFormPage();
    }

    @Test
    @DisplayName("Text input field test")
    void textInputTest(){
        String expectedText = "Test input...";
        webFormPage.fillText(expectedText);
        assertThat(webFormPage.textInput()).hasValue(expectedText);
    }

    @Test
    @DisplayName("Password field test")
    void passwordInputTest(){
        String expectedPassword = "TestPass123@";
        webFormPage.enterPassword(expectedPassword);
        assertThat(webFormPage.passwordInput()).hasValue(expectedPassword);
    }
}
