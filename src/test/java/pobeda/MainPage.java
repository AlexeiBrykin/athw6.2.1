package pobeda;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class MainPage {
    private final SelenideElement title = $x("/html/head/title");
    private final SelenideElement logo = $x("//*[@id=\"__next\"]/div[2]/header/div/a[1]/img");
    private final SelenideElement informationButton = $x("//*[@id=\"__next\"]/div[2]/header/div/div/div[1]/div[1]/a[1]");
    private final SelenideElement popUp = $x("//*[@id=\"__next\"]/div[2]/header/div/div/div[3]/div");
    private final SelenideElement popUpFail = $x("//*[@id=\"fail\"]");
    private final SelenideElement flightPrepare = $x("//*[@id=\"__next\"]/div[2]/header/div/div/div[3]/div/div/div/div[1]/a");
    private final SelenideElement usefulInfo = $x("//*[@id=\"__next\"]/div[2]/header/div/div/div[3]/div/div/div/div[2]/a");
    private final SelenideElement about = $x("//*[@id=\"__next\"]/div[2]/header/div/div/div[3]/div/div/div/div[3]/a");
    private final SelenideElement searchPanel = $x("//*[@id=\"__next\"]/div[2]/main/div/div[2]/div");
    private final SelenideElement searchFieldDeparture = $x("//input[@placeholder='Откуда']");
    private final SelenideElement searchFieldArrival = $x("//input[@placeholder='Куда']");
    private final SelenideElement searchDropdownDeparture = $x("//div[@class='dp-20s1up-root-suggestionName']");
    private final SelenideElement searchButton = $x("//div[contains(@class,'dp-1larn3f-root')]//button");
    private final SelenideElement departureDateFrame = $x("//*[@id=\"__next\"]/div[2]/main/div/div[2]/div[2]/div[2]/div[2]/form/div/div[1]/div/div[2]/div[1]/div/div[1]/div");
    private final SelenideElement bookingManagement = $x("//*[@id=\"__next\"]/div[2]/footer/div/div[1]/div[1]/div[3]");

    @Step("Open main page")
    public MainPage open() {
        Selenide.open("https://www.flypobeda.ru/");
        title.shouldBe();
        title.shouldHave(attribute("text", "Авиакомпания «Победа» - " +
                "купить авиабилеты онлайн, дешёвые билеты на самолёт, прямые и трансферные рейсы с пересадками"));
        logo.shouldBe(visible);
        return this;
    }

    @Step("Open popup")
    public void chekPopup() {
        informationButton.hover();
        popUp.shouldBe(visible, Duration.ofSeconds(10));
        flightPrepare.shouldBe(visible).shouldHave(text("Подготовка к полёту"));
        usefulInfo.shouldBe(visible).shouldHave(text("Полезная информация"));
        about.shouldBe(visible).shouldHave(text("О компании"));
    }


    @Step("Failed search")
    public void chekSearchFrameColor() {
        searchPanel.shouldBe(visible, Duration.ofSeconds(10));
        searchFieldDeparture.click();
        searchDropdownDeparture.shouldBe(visible).click();
        searchFieldArrival.sendKeys("Санкт-Петербург");
        searchFieldArrival.click();
        searchButton.click();
        departureDateFrame.shouldHave(cssValue("border-color", "rgb(213, 0, 98)"));
    }

    @Step("Go to Booking Management page")
    public void clickBookingManagement(){
        bookingManagement.scrollTo().shouldBe(clickable).click();
    }

    @Step("Open popup (should fail)")
    public void chekPopupFail() {
        informationButton.hover();
        popUpFail.shouldBe(visible, Duration.ofSeconds(10));
    }
}
