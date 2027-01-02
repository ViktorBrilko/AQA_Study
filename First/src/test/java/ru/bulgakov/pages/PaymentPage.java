package ru.bulgakov.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class PaymentPage {
    private final SelenideElement wantStartQAButton = $x("/html/body/div[2]/div/div/main/div/div/div[2]/aside/div[1]/div/div/span/div[1]/div/h3");

    public void priceCheck(String price){
        switchTo().window(1);

        sleep(2000);

        wantStartQAButton.shouldHave(text(price));
    }
}
