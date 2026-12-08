package ru.bulgakov.pages;
import java.time.Duration;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;

public class PaymentPage {

    // Проверяем, что на странице есть текст "Т
    // рудоустройство"
    public PaymentPage checkPageIsLoaded() {
        $("body").shouldHave(text("Трудоустройство"), Duration.ofSeconds(20));
        return this;
    }

    // Проверяем цену
    public PaymentPage checkPrice(String expectedPrice) {
        $("h3[class*='price']").shouldHave(text(expectedPrice));
        return this;
    }
}
