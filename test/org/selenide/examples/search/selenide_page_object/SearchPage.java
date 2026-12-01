package org.selenide.examples.search.selenide_page_object;

import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;

public class SearchPage {
  public void searchFor(String text) {
    $(By.name("q")).val(text).pressEnter();
  }
}
