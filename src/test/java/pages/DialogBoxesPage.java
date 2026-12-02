package pages;

import com.microsoft.playwright.Dialog;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;

public class DialogBoxesPage extends BasePage {

    private final Locator alertButton;
    private final Locator confirmButton;
    private final Locator promptButton;
    private final Locator modalButton;

    private final Locator textUnderConfirmButton;
    private final Locator textUnderPromptButton;

    private final Locator modalWindowBody;
    private final Locator closeModalButton;
    private final Locator saveModalButton;
    private final Locator textUnderModalButton;

    private String lastDialogMessage;

    public DialogBoxesPage(Page page) {
        super(page);
        this.alertButton = page.locator("#my-alert");
        this.confirmButton = page.locator("#my-confirm");
        this.promptButton = page.locator("#my-prompt");
        this.modalButton = page.locator("#my-modal");

        this.textUnderConfirmButton = page.locator("#confirm-text");
        this.textUnderPromptButton = page.locator("#prompt-text");

        this.modalWindowBody = page.locator(".modal-body");
        this.closeModalButton = page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Close").setExact(true));
        this.saveModalButton = page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Save changes").setExact(true));
        this.textUnderModalButton = page.locator("#modal-text");
    }

    @FunctionalInterface
    private interface DialogAction {
        void execute(Dialog dialog);
    }

    private void triggerDialog(Locator triggerButton, DialogAction action) {
        page.onceDialog(dialog -> {
            this.lastDialogMessage = dialog.message();
            action.execute(dialog);
        });
        triggerButton.click();
    }

    @Step("Launch alert and accept")
    public void launchAndAcceptAlert() {
        triggerDialog(alertButton, Dialog::accept);
    }

    @Step("Launch confirm and accept")
    public void launchAndAcceptConfirm() {
        triggerDialog(confirmButton, Dialog::accept);
    }

    @Step("Launch confirm and dismiss")
    public void launchAndDismissConfirm() {
        triggerDialog(confirmButton, Dialog::dismiss);
    }

    @Step("Launch prompt, enter '{promptText}' and accept")
    public void launchPromptEnterTextAndAccept(String promptText) {
        triggerDialog(promptButton, dialog -> dialog.accept(promptText));
    }

    @Step("Launch prompt, enter '{promptText}' and dismiss")
    public void launchPromptEnterTextAndDismiss(String promptText) {
        triggerDialog(promptButton, Dialog::dismiss);
    }

    @Step("Get last dialog message")
    public String getLastDialogMessage() {
        return lastDialogMessage;
    }

    public Locator getConfirmResult() {
        return textUnderConfirmButton;
    }

    public Locator getPromptResult() {
        return textUnderPromptButton;
    }

    @Step("Launch modal window")
    public void launchModalWindow() {
        modalButton.click();
        closeModalButton.waitFor();
    }

    public Locator getModalBody() {
        return modalWindowBody;
    }

    @Step("Close modal window")
    public void closeModalWindow() {
        closeModalButton.click();
    }

    @Step("Save modal window changes")
    public void saveModalWindow() {
        saveModalButton.click();
    }

    public Locator getModalResult() {
        return textUnderModalButton;
    }
}