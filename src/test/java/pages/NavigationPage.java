package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;

public class NavigationPage extends BasePage {

    private final Locator pageLeadText;

    private Locator getPageLink(String pageName) {
        return page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(pageName).setExact(true));
    };

    public NavigationPage(Page page){
        super(page);
        this.pageLeadText = page.locator("p.lead");
    }

    @Step("Navigate to {pageName} page")
    public void navigateTo(String pageName){
        getPageLink(pageName).click();
    }

    @Step
    public String getPageText(){
        return pageLeadText.innerText();
    }
}
