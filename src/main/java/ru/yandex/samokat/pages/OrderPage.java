package ru.yandex.samokat.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class OrderPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Поле "Имя"
    private final By nameField = By.xpath(".//input[@placeholder='* Имя']");

    // Поле "Фамилия"
    private final By surnameField = By.xpath(".//input[@placeholder='* Фамилия']");

    // Поле "Адрес"
    private final By addressField = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");

    // Поле "Станция метро"
    private final By metroField = By.xpath(".//input[@placeholder='* Станция метро']");

    // Станция метро из списка
    private final By metroStationOption = By.xpath(".//div[@class='select-search__select']/ul/li/button/div[2]");

    // Поле "Телефон"
    private final By phoneField = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");

    // Кнопка "Далее"
    private final By nextButton = By.xpath(".//button[text()='Далее']");

    // Поле "Когда привезти самокат"
    private final By dateField = By.xpath(".//input[@placeholder='* Когда привезти самокат']");

    // Выбранная дата в календаре
    private final By datePicker = By.xpath(".//div[contains(@class, 'day--selected')]");

    // Поле "Срок аренды"
    private final By rentalPeriodField = By.className("Dropdown-arrow");

    // Опция срока аренды
    private final By rentalPeriodOption = By.xpath(".//div[@class='Dropdown-option' and text()='сутки']");

    // Чекбокс "Черный жемчуг"
    private final By blackPearlCheckbox = By.id("black");

    // Чекбокс "Серая безысходность"
    private final By greyHopelessnessCheckbox = By.id("grey");

    // Поле "Комментарий"
    private final By commentField = By.xpath(".//input[@placeholder='Комментарий для курьера']");

    // Кнопка "Заказать"
    private final By orderButton = By.xpath(".//button[@class='Button_Button__ra12g Button_Middle__1CSJM' and text()='Заказать']");

    // Кнопка "Да" в подтверждении заказа
    private final By confirmButton = By.xpath(".//button[text()='Да']");

    // Окно успешного заказа
    private final By successModal = By.className("Order_ModalHeader__3FDaJ");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void fillFirstStep(String name, String surname, String address, String metro, String phone) {
        driver.findElement(nameField).sendKeys(name);
        driver.findElement(surnameField).sendKeys(surname);
        driver.findElement(addressField).sendKeys(address);
        driver.findElement(metroField).click();
        driver.findElement(metroField).sendKeys(metro);
        wait.until(ExpectedConditions.visibilityOfElementLocated(metroStationOption)).click();
        driver.findElement(phoneField).sendKeys(phone);
        driver.findElement(nextButton).click();
    }

    public void fillSecondStep(String date, String rentalPeriod, String color, String comment) {
        // Заполнение даты
        driver.findElement(dateField).sendKeys(date);
        driver.findElement(datePicker).click();

        // Выбор срока аренды
        driver.findElement(rentalPeriodField).click();
        driver.findElement(By.xpath(String.format(".//div[@class='Dropdown-option' and text()='%s']", rentalPeriod))).click();

        // Выбор цвета
        if (color.equals("black")) {
            driver.findElement(blackPearlCheckbox).click();
        } else if (color.equals("grey")) {
            driver.findElement(greyHopelessnessCheckbox).click();
        }

        // Комментарий
        driver.findElement(commentField).sendKeys(comment);

        // Нажатие кнопки заказа
        driver.findElement(orderButton).click();

        // Подтверждение заказа
        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmButton)).click();
    }

    public boolean isSuccessModalDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successModal)).isDisplayed();
    }
}
