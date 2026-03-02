package praktikum;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.*;

class IngredientTypeTests {

    @EnumSource(IngredientType.class)
    @ParameterizedTest(name = "IngredientType '{0}' корректен")
    @DisplayName("IngredientType: все значения перечисления присутствуют")
    void ingredientTypeValuesPresentTest(IngredientType type){
        assertNotNull(type);
        assertTrue(type == IngredientType.SAUCE || type == IngredientType.FILLING);
    }

    @Test
    @DisplayName("IngredientType: имена и приведение к нижнему регистру ожидаемы")
    void ingredientType_namesAndLowerCase(){
        assertEquals("SAUCE", IngredientType.SAUCE.name());
        assertEquals("FILLING", IngredientType.FILLING.name());
        assertEquals("sauce", IngredientType.SAUCE.toString().toLowerCase());
        assertEquals("filling", IngredientType.FILLING.toString().toLowerCase());
    }
}
