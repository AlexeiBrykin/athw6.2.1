package pobeda;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Flaky;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;

public class OrderInfo {
    private final SelenideElement policyCheckbox = $x("/html/body/div[1]/section/div[1]/div/div/div/div[2]/div/form/div[2]/div/div/label/span");
    private final SelenideElement searchButton = $x("/html/body/div[1]/section/div[1]/div/div/div/div[2]/div/form/div[1]/div/div/button");
    private final SelenideElement errorMessage = $x("/html/body/div[1]/section/div[1]/div/div/div[2]");

    @Step("Open Order Info")
    public OrderInfo open() {
        policyCheckbox.shouldBe(visible);
        searchButton.shouldBe(visible);
        return this;
    }

    @Flaky
    @Step("Get order error")
    public void getErrorMessage(){
        policyCheckbox.shouldBe().click();
        searchButton.shouldBe(clickable).click();
        errorMessage
                .shouldBe(visible)
                .shouldHave(text("Заказ с указанными параметрами не найден"));
    }
}
