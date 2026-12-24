package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.HomePage;
import pages.WebFormPage;

import java.net.URISyntaxException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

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
        webFormPage.fillPassword(expectedPassword);
        assertThat(webFormPage.passwordInput()).hasValue(expectedPassword);
    }

    @Test
    @DisplayName("Textarea input field test")
    void verifyTextAreInputFieldTest() {
        String expectedText = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed do eiusmod tempor incididunt ut labore et dolore magna aliqua.\n" +
                "Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat.\n" +
                "Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur.\n" +
                "Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt mollit anim id est laborum.\n";

        webFormPage.fillTextArea(expectedText);
        assertThat(webFormPage.textArea()).hasValue(expectedText);
    }

    @Test
    @DisplayName("Disabled input field test")
    void verifyDisabledInputFieldTest() {
        assertThat(webFormPage.disabledInput()).isDisabled();
        assertThat(webFormPage.disabledInput()).hasAttribute("placeholder", "Disabled input");
    }

    @Test
    @DisplayName("Readonly input field test")
    void verifyReadOnlyFieldTest() {
        assertThat(webFormPage.readOnlyInput()).isVisible();
        assertThat(webFormPage.readOnlyInput()).hasAttribute("readonly", "");
        assertThat(webFormPage.readOnlyInput()).hasValue("Readonly input");
    }

    @Test
    void verifyDropDownSelectFieldTest() {
        assertThat(webFormPage.selectedDropDownOption()).hasText("Open this select menu");

        webFormPage.selectOptionByLabel("Three");

        assertThat(webFormPage.selectedDropDownOption()).hasText("Three");
        assertThat(webFormPage.dropDown()).hasValue("3");
    }

    @Test
    @DisplayName("Dropdown (datalist) test: select option after entering value")
    void verifyDropDownDataListFieldTest() {
        assertThat(webFormPage.dataListOption(1)).hasAttribute("value", "New York");

        webFormPage.fillDataList("New York");

        assertThat(webFormPage.dataListInput()).hasValue("New York");
    }

    @Test
    @DisplayName("Upload file test")
    void verifyUploadFileTest() throws URISyntaxException {
        Path file = Paths.get(getClass().getClassLoader().getResource("files/Upload test.txt").toURI());

        webFormPage.uploadFile(file)
                .submit();

        assertThat(webFormPage.receivedMessage()).isVisible();
    }

    @Test
    @DisplayName("Checkboxes test")
    void verifyCheckboxesTest() {
        assertThat(webFormPage.checkedCheckbox()).isChecked();
        assertThat(webFormPage.uncheckedCheckbox()).not().isChecked();
    }

    @Test
    @DisplayName("Radio buttons tests")
    void verifyRadioButtonsTest() {
        assertThat(webFormPage.checkedRadioButton()).isChecked();
        assertThat(webFormPage.uncheckedRadioButton()).not().isChecked();
    }

    @Test
    @DisplayName("Color picker test")
    void verifyColorPickerTest() {
        assertThat(webFormPage.colorPicker()).hasValue("#563d7c");

        webFormPage.pickColor("#ff0000");
        assertThat(webFormPage.colorPicker()).hasValue("#ff0000");
    }

    @Test
    @DisplayName("Date picker test")
    void verifyDatePickerTest() {
        String expectedDate = LocalDate.now().format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));

        webFormPage.pickDate(expectedDate);

        assertThat(webFormPage.datePicker()).hasValue(expectedDate);
    }
}
