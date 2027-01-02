package ru.bulgakov.qa;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import ru.bulgakov.pages.AnimegoWelcomePage;
import ru.bulgakov.pages.BulgakovQAPage;

import static com.codeborne.selenide.Selenide.*;

public class SearchTest {

    @BeforeAll
    static void setUp() {
        Configuration.timeout = 3000;
    }

    @Test
    void mentoringPriceShouldeBe47000Test() {

        BulgakovQAPage bulgakovQAPage = new BulgakovQAPage();

        open("https://ivanbulgakovqa.ru/");
        bulgakovQAPage.clickOnMenuItem(4)
                .clickOnWantStartQAButton()
                .clickOnWantPayButton()
                .priceCheck("₽ 47 000.00");
    }

    @Test
    void notLoggedUserCantRateAnimeTest() {

        AnimegoWelcomePage animegoWelcomePage = new AnimegoWelcomePage();

        open("https://animego.me/");
        animegoWelcomePage.openSearch()
                .enterSearchQuery("Берсерк")
                .findItemInSearchListAndOpen("1997")
                .clickOnCurrentRating()
                .rateAnime(9)
                .checkErrorMessageText("Оставлять рейтинг могут только авторизованные пользователи. Войдите в аккаунт или зарегистрируйтесь.");

    }
}
