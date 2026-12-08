package ru.bulgakov.pages;
import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Selectors.byText;

public class MainPage {
    private final SelenideElement searchAutoTest = $("#searchInput");
    private final SelenideElement searchSuggestion = $$(".cdx-menu-item").findBy(text("Автоматизированное тестирование"));
    private final SelenideElement checkHeading = $("h1#firstHeading");

    public MainPage checkAutoTests() {

        // Вводим текст в поисковую строку Википедии
        searchAutoTest.setValue("Автоматизированное тестирование");
        // Ждем появления выпадающего списка и кликаем
        searchSuggestion.shouldBe(visible, Duration.ofSeconds(5)).click();
        // Проверяем заголовок статьи
        checkHeading.shouldHave(text("Автоматизированное тестирование"));
        return this;
    }
}