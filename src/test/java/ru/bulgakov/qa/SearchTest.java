package ru.bulgakov.qa;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.Test;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;
import com.codeborne.selenide.WebDriverRunner;
import java.time.Duration;
import com.codeborne.selenide.Selenide;

public class SearchTest {
    /* @Test
    void newTest()
    {
        /*
        * Тест-кейс - проверить, что предоплата 47 000 р
        */
        //Configuration.holdBrowserOpen = true;
        /*open("https://ya.ru/");
        $("#text").setValue("bulgakov qa");
        $("[type=submit]").click();
        $(byText("Не сейчас")).click();

        // нажать "Продолжить"
        $$("button").findBy(text("Продолжить")).shouldBe(visible).click();
        $(byText("ivanbulgakovqa.ru")).click();
        sleep(3000);
        switchTo().window(1);
        $$(".t-menu__link-item").last().click();
        $x("/html/body/div[1]/div[42]/div/div/div[32]/div/a").click();
        $(byText("Бегу оплачивать")).click();
        switchTo().window(2);
        Selenide.open("https://app.lava.top/products/67092c3b-d821-4912-b67c-06c23b7898bb");

        $("body").shouldHave(text("Трудоустройство"), Duration.ofSeconds(20));

        $("h3[class*='price']").shouldHave(text("₽ 48 000.00"));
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
        open("https://ya.ru/");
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
        sleep(3000);

    }
}
