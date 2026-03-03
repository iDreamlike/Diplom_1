package praktikum;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class BunTests {

    @ParameterizedTest(name = "Bun: name={0}, price={1}")
    @CsvSource({
            "Флюоресцентная булка R2-D3, 988",
            "Краторная булка N-200i, 1255",
            "Джедайская булка силы 3000, 3000"
    })
    @DisplayName("Bun: геттеры возвращают корректные значения")
    void bunGettersTest(String name, float price){
        Bun bun = new Bun(name, price);
        assertEquals(name, bun.getName());
        assertEquals(price, bun.getPrice());
    }

    @Test
    @DisplayName("Bun: конструктор задаёт поля name и price")
    void shouldSetNameAndPrice_whenBunCreatedTest(){
        Bun bun = new Bun("Джедайская булка силы 3000", 3000f);
        assertAll(
                () -> assertEquals("Джедайская булка силы 3000", bun.name),
                () -> assertEquals(3000f, bun.price)
        );
    }
}
