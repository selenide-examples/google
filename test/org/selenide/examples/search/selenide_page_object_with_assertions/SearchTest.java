package org.selenide.examples.search.selenide_page_object_with_assertions;

import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.open;

public class SearchTest {
  @Test
  public void userCanSearch() {
    open(SearchTest.class.getResource("/search.html"));
    new SearchPage().searchFor("selenide java");

    SearchResultsPage results = new SearchResultsPage();
    results.checkResultsSizeIsAtLeast(1);
    results.checkResultHasTest(0, "concise Java library for stable UI tests");
  }
}
