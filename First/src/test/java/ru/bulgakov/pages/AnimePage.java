package ru.bulgakov.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class AnimePage {
    private final SelenideElement currentRatingStar = $(".entity-rating__user-star");
    private final SelenideElement errorMessage = $(".bg-danger");
    private final ElementsCollection ratingStars = $$(".rate_star");

    public AnimePage clickOnCurrentRating() {
        currentRatingStar.click();

        return this;
    }

    public AnimePage rateAnime(int starNumber) {
        ratingStars.get(starNumber).click();

        return this;
    }

    public void checkErrorMessageText(String text) {
        errorMessage.shouldHave(text(text));
    }

}
