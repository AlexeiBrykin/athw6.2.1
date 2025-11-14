
package pobeda;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.*;

import static com.codeborne.selenide.Selenide.closeWebDriver;

@Nested
@Epic("Pobeda")
public class Tests {
    MainPage mp = new MainPage();
    BookingManagement bm = new BookingManagement();
    OrderInfo oi = new OrderInfo();
    @BeforeEach
    public void setUp() {
        Configuration.pageLoadTimeout = 35000;
        Configuration.browserSize = "1920x1080"; // Конкретный размер вместо fullscreen
    }

    @Test
    @DisplayName("Проверка визуала главной страницы")
    @Description("MainPage visual")
    @Feature("Visual")
    public void checkMainPageVisual() {
        mp.open();
        mp.chekPopup();
    }

    @Test
    @DisplayName("Проверка ошибки поиска билета")
    @Description("Search error")
    @Feature("Errors")
    public void checkMainPageSearch() {
        mp.open();
        mp.chekSearchFrameColor();
    }

    @Test
    @DisplayName("Проверка бронирования")
    @Description("Booking error")
    @Feature("Errors")
    public void chekBoockingManagement() {
        mp.open();
        mp.clickBookingManagement();
        bm.open();
        bm.checkBookingFail();
        oi.open();
        oi.getErrorMessage();
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }
}
