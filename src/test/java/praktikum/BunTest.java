package praktikum;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class BunTest {

    @ParameterizedTest(name = "Bun: name={0}, price={1}")
    @CsvSource({
            "черная булка, 100",
            "белая булка, 200",
            "красная булка, 300"
    })
    @DisplayName("Bun: геттеры возвращают корректные значения")
    void bun_getters(String name, float price){
        Bun bun = new Bun(name, price);
        assertEquals(name, bun.getName());
        assertEquals(price, bun.getPrice());
    }

    @Test
    @DisplayName("Bun: конструктор задаёт поля name и price")
    void bun_constructor_setsFields(){
        Bun bun = new Bun("тестовая булка", 100f);
        assertAll(
                () -> assertEquals("тестовая булка", bun.name),
                () -> assertEquals(100f, bun.price)
        );
    }
}
