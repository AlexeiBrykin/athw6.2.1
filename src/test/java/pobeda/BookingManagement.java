package pobeda;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.*;

public class BookingManagement {
    private final SelenideElement clientNameField = $x("//*[@id=\"__next\"]/div[2]/main/div[3]/div[1]/form/div/div[1]/div/div/input");
    private final SelenideElement bookingNumber = $x("//*[@id=\"__next\"]/div[2]/main/div[3]/div[1]/form/div/div[2]/div/div/input");
    private final SelenideElement searchButton = $x("//*[@id=\"__next\"]/div[2]/main/div[3]/div[1]/form/div/div[3]/button");

    @Step("Open Booking Management")
    public BookingManagement open() {
        clientNameField.shouldBe();
        bookingNumber.shouldBe();
        searchButton.shouldBe();
        return this;
    }

    @Step("Provide fake data")
    public void checkBookingFail(){
        clientNameField.sendKeys("Qwerty");
        bookingNumber.sendKeys("XXXXXX");
        searchButton.click();
        Selenide.switchTo().window(1);
    }
}
