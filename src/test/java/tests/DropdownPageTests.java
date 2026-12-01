package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.DropdownPage;
import pages.HomePage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class DropdownPageTests extends BaseTest {

    private DropdownPage dropdownPage;

    @BeforeEach
    void openDropdownPageFromHomePage() {
        dropdownPage = new HomePage(page)
                .openHomePage()
                .openDropdownPage();
    }

    @Test
    @DisplayName("Left-click test")
    void leftClickTest() {
        dropdownPage.openByLeftClick(1);

        assertThat(dropdownPage.getMenu(1)).isVisible();
        assertThat(dropdownPage.getMenuItem(1, "Action")).hasText("Action");
    }

    @Test
    @DisplayName("Right-click test")
    void rightClickTest() {
        dropdownPage.openByRightClick(2);

        assertThat(dropdownPage.getMenu(2)).isVisible();
        assertThat(dropdownPage.getMenuItem(2, "Another action")).hasText("Another action");
    }

    @Test
    @DisplayName("Double-click test")
    void doubleClickTest() {
        dropdownPage.openByDoubleClick(3);

        assertThat(dropdownPage.getMenu(3)).isVisible();
        assertThat(dropdownPage.getMenuItem(3, "Something else here")).hasText("Something else here");
    }
}
