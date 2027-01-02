package ru.bulgakov.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class BulgakovQAPage {

    private final ElementsCollection headerMenuElement = $$(".t-menu__list li");
    private final SelenideElement wantStartQAButton = $x("/html/body/div[1]/div[42]/div/div/div[32]/div/a");
    private final SelenideElement wantPayButton = $(byText("Бегу оплачивать"));

    public BulgakovQAPage clickOnMenuItem(int itemNumber){
        headerMenuElement.get(itemNumber).click();

        return this;
    }

    public BulgakovQAPage clickOnWantStartQAButton(){
        wantStartQAButton.click();

        return this;
    }

    public PaymentPage clickOnWantPayButton(){
        wantPayButton.click();

        return new PaymentPage();
    }

}
