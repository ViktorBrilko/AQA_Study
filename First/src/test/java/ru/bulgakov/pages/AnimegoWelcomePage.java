package ru.bulgakov.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

public class AnimegoWelcomePage {

    private final SelenideElement searchButton = $("button[aria-label=\"Открыть поиск\"]");
    private final SelenideElement searchBar = $("#search-form-navbar");

    public AnimegoWelcomePage openSearch() {
        searchButton.click();

        return this;
    }

    public AnimegoWelcomePage enterSearchQuery(String searchQuery) {
        searchBar.setValue(searchQuery);

        return this;
    }

    public AnimePage findItemInSearchListAndOpen(String itemInformation) {
        $(byText(itemInformation)).click();

        return new AnimePage();
    }
}
