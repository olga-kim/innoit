package org.innoit.task.page;

import com.microsoft.playwright.options.AriaRole;
import org.innoit.task.config.ConfigReader;

public class LoginPage extends BasePage {

    private static final String URL = ConfigReader.getUrl() + "/login";

    public void open() {
        page.navigate(URL);
    }

    public void login(String username, String password) {
        page.fill("#username", username);
        page.fill("#password", password);
        page.getByRole(AriaRole.BUTTON).click();
    }

    public boolean isOpen() {
        return page.locator("#username")
                .isVisible()
                && page.locator("#password")
                .isVisible();
    }

    public boolean isUrlCorrect() {
        return page.url().contains("login");
    }

    public boolean isInvalidUsernameErrorDisplayed() {
        return page.getByText("Your username is invalid!").isVisible();
    }

    public boolean isInvalidPasswordErrorDisplayed() {
        return page.getByText("Your password is invalid!").isVisible();
    }
}
