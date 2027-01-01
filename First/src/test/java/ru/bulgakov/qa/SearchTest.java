package ru.bulgakov.qa;

import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class SearchTest {

/*    @Test
    void mentoringPriceShouldeBe47000Test() {
        // начала появляться капча и пришлось сразу идти на сайт
        // open("https://ya.ru/");
        // $("#text").setValue("bulgakov qa");
        // $("[type=submit]").click();

        open("https://ivanbulgakovqa.ru/");
        $$(".t-menu__list li").last().click();
        $x("/html/body/div[1]/div[42]/div/div/div[32]/div/a").click();
        $(byText("Бегу оплачивать")).click();

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        switchTo().window(1);
        $x("/html/body/div[2]/div/div/main/div/div/div[2]/aside/div[1]/div/div/span/div[1]/div/h3").shouldHave(text("₽ 41 000.00"));
    }*/

    @Test
    void notLoggedUserCantRateAnimeTest() {
        open("https://animego.me/");
        $("button[aria-label=\"Открыть поиск\"]").click();
        $("#search-form-navbar").setValue("Берсерк");
        $(byText("1997")).click();
        $(".entity-rating__user-star").click();
        $$(".rate_star").last().click();

        $(".bg-danger").shouldHave(text("Оставлять рейтинг могут только авторизованные пользователи. Войдите в аккаунт или зарегистрируйтесь."));

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
