package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.DialogBoxesPage;
import pages.HomePage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class DialogBoxesPageTests extends BaseTest {

    private DialogBoxesPage dialogBoxesPage;

    @BeforeEach
    void openDialogBoxesPageFromHomePage() {
        dialogBoxesPage = new HomePage(page)
                .openHomePage()
                .openDialogBoxesPage();
    }

    @Test
    @DisplayName("Verify alert text")
    void verifyAlertTextTest() {
        dialogBoxesPage.launchAndAcceptAlert();

        assertEquals("Hello world!", dialogBoxesPage.getLastDialogMessage());
    }

    @Test
    @DisplayName("Accept confirm alert")
    void acceptAlertTest() {
        dialogBoxesPage.launchAndAcceptConfirm();

        assertEquals("Is this correct?", dialogBoxesPage.getLastDialogMessage());
        assertThat(dialogBoxesPage.getConfirmResult()).hasText("You chose: true");
    }

    @Test
    @DisplayName("Dismiss confirm alert")
    void dismissConfirmAlertTest() {
        dialogBoxesPage.launchAndDismissConfirm();

        assertEquals("Is this correct?", dialogBoxesPage.getLastDialogMessage());
        assertThat(dialogBoxesPage.getConfirmResult()).hasText("You chose: false");
    }

    @Test
    @DisplayName("Enter prompted name and accept")
    void enterPromptedNameAndAcceptTest() {
        dialogBoxesPage.launchPromptEnterTextAndAccept("John Doe");

        assertEquals("Please enter your name", dialogBoxesPage.getLastDialogMessage());
        assertThat(dialogBoxesPage.getPromptResult()).hasText("You typed: John Doe");
    }

    @Test
    @DisplayName("Enter prompted name and cancel")
    void enterPromptedNameAndCancelTest() {
        dialogBoxesPage.launchPromptEnterTextAndDismiss("John Doe");

        assertEquals("Please enter your name", dialogBoxesPage.getLastDialogMessage());
        assertThat(dialogBoxesPage.getPromptResult()).hasText("You typed: null");
    }

    @Test
    @DisplayName("Close modal window")
    void closeModalWindowTest() {
        dialogBoxesPage.launchModalWindow();

        assertThat(dialogBoxesPage.getModalBody()).isVisible();
        assertThat(dialogBoxesPage.getModalBody()).hasText("This is the modal body");

        dialogBoxesPage.closeModalWindow();

        assertThat(dialogBoxesPage.getModalResult()).hasText("You chose: Close");
    }

    @Test
    @DisplayName("Save modal window changes")
    void saveModalWindowChangesTest() {
        dialogBoxesPage.launchModalWindow();

        assertThat(dialogBoxesPage.getModalBody()).isVisible();
        assertThat(dialogBoxesPage.getModalBody()).hasText("This is the modal body");

        dialogBoxesPage.saveModalWindow();

        assertThat(dialogBoxesPage.getModalResult()).hasText("You chose: Save changes");
    }
}
