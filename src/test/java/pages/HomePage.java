package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import constants.Constants;
import io.qameta.allure.Step;

public class HomePage extends BasePage {

    private final Locator chapterLocator = page.locator("h5.card-title");
    private final Locator titleLocator = page.locator("h1.display-4");
    private final Locator loginFormLink = page.locator("a[href='login-form.html']");
    private final Locator dragAndDropLink = page.locator("a[href='drag-and-drop.html']");
    private final Locator iFramesLink = page.locator("a[href='iframes.html']");
    private final Locator framesLink = page.locator("a[href='frames.html']");
    private final Locator navigationLink = page.locator("a[href='navigation1.html']");
    private final Locator dropdownMenuLink = page.locator("a[href='dropdown-menu.html']");
    private final Locator dialogBoxesLink = page.locator("a[href='dialog-boxes.html']");
    private final Locator webFormLink = page.locator("a[href='web-form.html']");

    public  HomePage(Page page) {
        super(page);
    }

    @Step("Open Home Page")
    public HomePage openHomePage() {
        navigateTo(Constants.HOME_PAGE_URL);
        return this;
    }

    @Step("Get Home Page title")
    public String getTitle() {
        return titleLocator.innerText();
    }

    @Step("Count all chapters on Home Page")
    public int countChapters() {
        return chapterLocator.count();
    }

    @Step("Open Login Form Page")
    public LoginPage openLoginFormPage() {
        loginFormLink.click();
        return new LoginPage(page);
    }

    @Step("Open Drag and Drop Page")
    public DragAndDropPage openDragAndDropPage() {
        dragAndDropLink.click();
        return new DragAndDropPage(page);
    }

    @Step("Open IFrames page")
    public IFramePage openIFramePage() {
        iFramesLink.click();
        return new IFramePage(page);
    }

    @Step("Open Frames page")
    public FramesPage openFramesPage(){
        framesLink.click();
        return new FramesPage(page);
    }

    @Step("Open Navigation page")
    public NavigationPage openNavigationPage(){
        navigationLink.click();
        return new NavigationPage(page);
    }

    @Step("Open Dropdown page")
    public DropdownPage openDropdownPage(){
        dropdownMenuLink.click();
        return new DropdownPage(page);
    }

    @Step("Open Dialog boxes page")
    public DialogBoxesPage openDialogBoxesPage(){
        dialogBoxesLink.click();
        return new DialogBoxesPage(page);
    }

    @Step("Open Web form page")
    public WebFormPage openWebFormPage(){
        webFormLink.click();
        return new WebFormPage(page);
    }
}
