package org.innoit.task;

import net.bytebuddy.utility.RandomString;
import org.assertj.core.api.SoftAssertions;
import org.innoit.task.page.LoginPage;
import org.innoit.task.page.SecurePage;
import org.junit.jupiter.api.Test;

public class LoginTest extends BaseTest {

    private static final String LOGIN = "tomsmith";
    private static final String PASSWORD = "SuperSecretPassword!";

    @Test
    public void shouldLoginSuccessfully() {
        LoginPage loginPage = webPageInstance(LoginPage.class);
        loginPage.open();
        loginPage.login(LOGIN, PASSWORD);
        SecurePage securePage = webPageInstance(SecurePage.class);

        SoftAssertions.assertSoftly(s -> {
            s.assertThat(securePage.isOpen()).isTrue();
            s.assertThat(securePage.isUrlCorrect()).isTrue();
        });
    }

    @Test
    public void shouldNotLoginWithWrongCredentials() {
        LoginPage loginPage = webPageInstance(LoginPage.class);
        loginPage.open();
        loginPage.login(RandomString.make(10), RandomString.make(15));

        SoftAssertions.assertSoftly(s -> {
            s.assertThat(loginPage.isOpen()).isTrue();
            s.assertThat(loginPage.isUrlCorrect()).isTrue();
            s.assertThat(loginPage.isInvalidUsernameErrorDisplayed()).isTrue();
        });
    }

    @Test
    public void shouldNotLoginWithWrongPassword() {
        LoginPage loginPage = webPageInstance(LoginPage.class);
        loginPage.open();
        loginPage.login(LOGIN, RandomString.make(15));

        SoftAssertions.assertSoftly(s -> {
            s.assertThat(loginPage.isOpen()).isTrue();
            s.assertThat(loginPage.isUrlCorrect()).isTrue();
            s.assertThat(loginPage.isInvalidPasswordErrorDisplayed()).isTrue();
        });
    }

    @Test
    public void shouldLogoutSuccessfully() {
        LoginPage loginPage = webPageInstance(LoginPage.class);
        loginPage.open();
        loginPage.login(LOGIN, PASSWORD);
        SecurePage securePage = webPageInstance(SecurePage.class);
        securePage.logout();

        SoftAssertions.assertSoftly(s -> {
            s.assertThat(loginPage.isOpen()).isTrue();
            s.assertThat(loginPage.isUrlCorrect()).isTrue();
        });
    }
}
