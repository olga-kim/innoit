package org.innoit.task.page;

public class SecurePage extends BasePage {

    public void logout() {
        page.locator(".button").click();
    }

    public boolean isOpen() {
        return page.getByText("Secure Area").first().isVisible();
    }

    public boolean isUrlCorrect() {
        return page.url().contains("secure");
    }
}
