package org.selenide.examples.search.selenide_page_object;

import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.open;

public class SearchTest {
  @Test
  public void userCanSearch() {
    open(SearchTest.class.getResource("/search.html"));
    new SearchPage().searchFor("selenide java");

    SearchResultsPage results = new SearchResultsPage();
    results.getResults().shouldHave(sizeGreaterThan(1));
    results.getResult(0).shouldHave(
        text("Selenide"),
        text("concise Java library for stable UI tests")
    );
  }
}
