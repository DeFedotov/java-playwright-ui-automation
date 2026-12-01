package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.MouseButton;
import io.qameta.allure.Step;

public class DropdownPage extends BasePage {

    public DropdownPage(Page page) {
        super(page);
    }

    private Locator dropdownTrigger(int index) {
        return page.locator("#my-dropdown-" + index);
    }

    private Locator dropdownMenu(int index) {
        return switch (index) {
            case 1 -> page.locator("ul.dropdown-menu.show");
            case 2 -> page.locator("#context-menu-2");
            case 3 -> page.locator("#context-menu-3");
            default -> throw new IllegalArgumentException("Unsupported dropdown index: " + index);
        };
    }

    private Locator menuItemByText(int index, String itemText) {
        return dropdownMenu(index).getByRole(
                AriaRole.LINK,
                new Locator.GetByRoleOptions().setName(itemText).setExact(true));
    }

    @Step("Open dropdown #{index} with left click")
    public void openByLeftClick(int index) {
        dropdownTrigger(index).click();
    }

    @Step("Open dropdown #{index} with right click")
    public void openByRightClick(int index) {
        dropdownTrigger(index).click(new Locator.ClickOptions().setButton(MouseButton.RIGHT));
    }

    @Step("Open dropdown #{index} with double click")
    public void openByDoubleClick(int index) {
        dropdownTrigger(index).dblclick();
    }

    public Locator getMenu(int index) {
        return dropdownMenu(index);
    }

    public Locator getMenuItem(int index,  String itemText) {
        return menuItemByText(index, itemText);
    }
}
