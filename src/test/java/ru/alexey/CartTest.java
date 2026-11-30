package ru.alexey;

import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Epic("Интернет магазин")// указывает глобальную функцию, его предназначение
@Feature("Корзина")
@Owner("QA Alexey")
public class CartTest {

    private final String shopName = "Кофейня у дома";
    private final List<String> cart = new ArrayList<>();

    @Test
    @DisplayName("Добавление товара в корзину")
    @Description("Проверка добавления товара и отображение в корзине")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Управление товарами")
    @Tag("smoke")
    public void checkoutTest() {
        addItem("Кофеварка");
        addItem("Фильтры");
        removeItem("Фильтры");
        checkCartSize(1);
    }


    @Step("Добавить в корзину товар [{name}]")
    @DisplayName("Добавляет товар в корзину")
    @Description("добавляем конкретный товар в корзину с названием")
    @Severity(SeverityLevel.CRITICAL)
    @Story("добавляем конкретный товар в корзину с названием") // нюансы сценария
    public void addItem(String name) {
        cart.add(name);
    }

    @Step("Удалить из корзины товар [{name}]")
    public void removeItem(String name) {
        cart.remove(name);
    }

    @Step("Магазин [{this.shopName}]: проверить, что товаров в корзине {expected}")
    public void checkCartSize(int expected) {
        assertEquals(expected, cart.size());
    }
}
