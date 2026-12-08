package ru.bulgakov.pages;
import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.*;

public class YandexSearchResultPage {
    // private final SelenideElement submit = $("[type=submit]");
    private final SelenideElement notNow = $(byText("Не сейчас"));
    private final SelenideElement buttonContinue = $$("button").findBy(text("Продолжить"));

    public YandexSearchResultPage closeDefaultBrowserSelectWindow (){
        sleep(2000);
        if (notNow.isDisplayed()) {
            notNow.click();
        }
        if (buttonContinue.isDisplayed()) {
            buttonContinue.click();
        }
        return this;
    }
    // для bulgakov qa
    /*public WelcomePage openLink (String websiteName){
        $(byText(websiteName)).click();
        switchTo().window(1);
        return new WelcomePage();
    }*/
    //для Википедии
    public MainPage openLink (String websiteName){
        $(byText(websiteName)).click();
        switchTo().window(1);
        return new MainPage();
    }
}
