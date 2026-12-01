package org.selenide.examples.search.selenide_straightforward;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;

public class SearchTest {
  @Test
  public void search_selenide() {
    open(SearchTest.class.getResource("/search.html"));
    $(By.name("q")).val("selenide java").pressEnter();
    $$("[data-testid=\"result\"]").shouldHave(sizeGreaterThan(1));
    $("[data-testid=\"result\"]").shouldBe(visible).shouldHave(
        text("Selenide"),
        text("concise Java library for stable UI tests"),
        text("selenide.org"));
  }
}
