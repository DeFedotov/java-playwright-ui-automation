package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import pages.HomePage;
import pages.NavigationPage;

import java.util.stream.Stream;

import static constants.NavigationConstants.*;
import static org.assertj.core.api.Assertions.assertThat;

public class NavigationTests extends BaseTest{

    private NavigationPage navigationPage;

    @BeforeEach
    void openNavigationPageFromHomePage(){
        navigationPage = new HomePage(page)
                .openHomePage()
                .openNavigationPage();
    }

    static Stream<Arguments> navigationCases() {
        return Stream.of(
                Arguments.of("Navigate to page 2", "2", SECOND_PAGE_TEXT),
                Arguments.of("Navigate to next page from page 2", "Next", THIRD_PAGE_TEXT),
                Arguments.of("Navigate to previous page from page 2", "Previous", FIRST_PAGE_TEXT)
        );
    }

    @ParameterizedTest(name = "[{index}] {0}")
    @MethodSource("navigationCases")
    @DisplayName("Pagination navigation")
    void navigationTest(String caseName, String targetPage, String expectedText) {
        navigationPage.navigateTo("2");
        if (!"2".equals(targetPage)) {
            navigationPage.navigateTo(targetPage);
        }

        assertThat(navigationPage.getPageText()).isEqualTo(expectedText);
    }
}
