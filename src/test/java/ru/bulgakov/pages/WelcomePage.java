package ru.bulgakov.pages;
import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Selectors.byText;

public class WelcomePage {
    private final SelenideElement lastMenuItem = $$(".t-menu__link-item").last();
    private final SelenideElement trainingLink = $x("/html/body/div[1]/div[42]/div/div/div[32]/div/a");
    private final SelenideElement goToPaymentButton = $(byText("Бегу оплачивать"));

    public PaymentPage clickPrice() {
        lastMenuItem.click();
        trainingLink.click();
        goToPaymentButton.click();
        switchTo().window(2); // Переключение на вкладку с оплатой
        return new PaymentPage();
    }
}
