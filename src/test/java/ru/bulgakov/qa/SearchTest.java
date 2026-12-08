package ru.bulgakov.qa;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;
import com.codeborne.selenide.Configuration;
import ru.bulgakov.pages.WelcomePage;
import ru.bulgakov.pages.YandexSearchPage;

public class SearchTest {
     /*@Test
     @DisplayName("Проверить, что цена обучения 47 000 р")
     @Tag("POSITIVE")
    void mentoringPriceShouldBe47000Test() {
         //Тест-кейс - проверить, что предоплата 47 000 р
         Configuration.timeout = 4000;
         open("https://ya.ru/", YandexSearchPage.class)
                 .search("bulgakov qa")
                 .submit()
                 .closeDefaultBrowserSelectWindow()
                 .openLink("ivanbulgakovqa.ru")
                 .clickPrice()
                 .checkPageIsLoaded()
                 .checkPrice("₽ 47 000.00");

    }*/

    @Test
    void MyFirstTest ()
    {
        /*
        * Тест - кейс
        * 1. Открыть поисковик (Яндекс)
        * 2. Ввести данные сайта Википедия
        * 3. Нажать кнопку Поиск
        * 4. Найти нужный сайт, кликнуть на него
        * 5. В поисковую строку ввести Автоматизированное тестирование
        * 6. В выпадающем списке выбрать нужную строку
        * 7. Проверить, что загрузилась нужная статья
        */
        open("https://ya.ru/", YandexSearchPage.class)
                .search("Википедия")
                .submit()
                .closeDefaultBrowserSelectWindow()
                .openLink("ru.wikipedia.org")
                .checkAutoTests();

       /* open("https://ya.ru/");
        $("#text").setValue("Википедия");
        $("[type=submit]").click();
        $(byText("Не сейчас")).click();
        // нажать "Продолжить"
        $$("button").findBy(text("Продолжить")).shouldBe(visible).click();
        $(byText("ru.wikipedia.org")).click();
        switchTo().window(1);
        $("#searchInput").setValue("Автоматизированное тестирование");
        $$(".cdx-menu-item").findBy(text("Автоматизированное тестирование")).shouldBe(visible, Duration.ofSeconds(5)).click();
        $("h1#firstHeading").shouldHave(text("Автоматизированное тестирование"));
        sleep(3000);*/

    }
}
