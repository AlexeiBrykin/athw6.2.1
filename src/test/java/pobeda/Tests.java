
package pobeda;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@Nested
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
    public void checkMainPageVisual() {
        mp.open();
        mp.chekPopup();
    }

    @Test
    public void checkMainPageSearch() {
        mp.open();
        mp.chekSearchFrameColor();
    }

    @Test
    public void chekBoockingManagement() {
        mp.open();
        mp.clickBookingManagement();
        bm.open();
        bm.checkBookingFail();
        oi.open();
        oi.getErrorMessage();
    }
}
