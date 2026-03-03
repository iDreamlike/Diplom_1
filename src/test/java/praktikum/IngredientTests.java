package praktikum;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class IngredientTests {

    @ParameterizedTest(name = "Ingredient: type={0}, name={1}, price={2}")
    @CsvSource({
            "SAUCE, Соус Spicy-X, 90",
            "SAUCE, Соус фирменный Space Sauce, 80",
            "FILLING, Мясо бессмертных моллюсков Protostomia, 1337",
            "FILLING, Биокотлета из марсианской Магнолии, 424"
    })
    @DisplayName("Ingredient: геттеры возвращают корректные значения")
    void ingredientGettersTest(String typeName, String name, float price){
        IngredientType type = IngredientType.valueOf(typeName);
        Ingredient ingredient = new Ingredient(type, name, price);
        assertEquals(type, ingredient.getType());
        assertEquals(name, ingredient.getName());
        assertEquals(price, ingredient.getPrice());
    }

    @Test
    @DisplayName("Ingredient: конструктор задаёт поля type, name, price")
    void shouldSetTypeNameAndPrice_whenIngredientCreatedTest(){
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "Соус Spicy-X", 20);
        assertAll(
                () -> assertEquals(IngredientType.SAUCE, ingredient.type),
                () -> assertEquals("Соус Spicy-X", ingredient.name),
                () -> assertEquals(20f, ingredient.price)
        );
    }
}
