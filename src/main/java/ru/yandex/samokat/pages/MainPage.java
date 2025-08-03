package ru.yandex.samokat.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainPage {
    private final WebDriver driver;

    // Кнопка "Заказать" вверху страницы
    private final By topOrderButton = By.xpath(".//button[@class='Button_Button__ra12g' and text()='Заказать']");

    // Кнопка "Заказать" внизу страницы
    private final By bottomOrderButton = By.xpath(".//button[@class='Button_Button__ra12g Button_Middle__1CSJM' and text()='Заказать']");

    // Кнопка "Да все привыкли" в куки
    private final By cookieButton = By.id("rcc-confirm-button");

    // Вопросы о важном - список вопросов
    private final By faqQuestions = By.xpath(".//div[@class='accordion__button']");

    // Ответы на вопросы
    private final By faqAnswers = By.xpath(".//div[@class='accordion__panel']/p");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get("https://qa-scooter.praktikum-services.ru/");
    }

    public void acceptCookies() {
        driver.findElement(cookieButton).click();
    }

    public void clickTopOrderButton() {
        driver.findElement(topOrderButton).click();
    }

    public void clickBottomOrderButton() {
        driver.findElement(bottomOrderButton).click();
    }

    public void clickFaqQuestion(int index) {
        driver.findElements(faqQuestions).get(index).click();
    }

    public String getFaqAnswer(int index) {
        return driver.findElements(faqAnswers).get(index).getText();
    }
}

//PR
