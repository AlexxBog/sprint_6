package ru.yandex.samokat.tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import ru.yandex.samokat.pages.MainPage;
import ru.yandex.samokat.pages.OrderPage;
import java.time.Duration;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderTest {
    private WebDriver driver;
    private MainPage mainPage;
    private OrderPage orderPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        mainPage = new MainPage(driver);
        orderPage = new OrderPage(driver);
        mainPage.open();
        mainPage.acceptCookies();
    }

    private static Stream<OrderData> orderDataProvider() {
        return Stream.of(
                new OrderData(
                        "Иван",
                        "Иванов",
                        "ул. Ленина, 1",
                        "Сокольники",
                        "+79991234567",
                        "01.01.2023",
                        "сутки",
                        "black",
                        "Позвонить за час"
                ),
                new OrderData(
                        "Петр",
                        "Петров",
                        "ул. Пушкина, 10",
                        "Черкизовская",
                        "+79998765432",
                        "02.01.2023",
                        "двое суток",
                        "grey",
                        "Не звонить"
                )
        );
    }

    @ParameterizedTest
    @MethodSource("orderDataProvider")
    public void testOrderViaTopButton(OrderData data) {
        mainPage.clickTopOrderButton();
        orderPage.fillFirstStep(data.name, data.surname, data.address, data.metro, data.phone);
        orderPage.fillSecondStep(data.date, data.rentalPeriod, data.color, data.comment);
        assertTrue(orderPage.isSuccessModalDisplayed(), "Модальное окно успешного заказа не отображается");
    }

    @ParameterizedTest
    @MethodSource("orderDataProvider")
    public void testOrderViaBottomButton(OrderData data) {
        mainPage.clickBottomOrderButton();
        orderPage.fillFirstStep(data.name, data.surname, data.address, data.metro, data.phone);
        orderPage.fillSecondStep(data.date, data.rentalPeriod, data.color, data.comment);
        assertTrue(orderPage.isSuccessModalDisplayed(), "Модальное окно успешного заказа не отображается");
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    static class OrderData {
        String name;
        String surname;
        String address;
        String metro;
        String phone;
        String date;
        String rentalPeriod;
        String color;
        String comment;

        public OrderData(String name, String surname, String address, String metro, String phone,
                         String date, String rentalPeriod, String color, String comment) {
            this.name = name;
            this.surname = surname;
            this.address = address;
            this.metro = metro;
            this.phone = phone;
            this.date = date;
            this.rentalPeriod = rentalPeriod;
            this.color = color;
            this.comment = comment;
        }
    }
}