package praktikum;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BurgerTests {

    private Bun bun(String name, float price){
        return new Bun(name, price);
    }

    private Ingredient ingredient(IngredientType type, String name, float price){
        return new Ingredient(type, name, price);
    }

    @Test
    @DisplayName("getPrice: учитывает двойную стоимость булки и все ингредиенты")
    void getPrice_includesBunsAndIngredientsTest(){
        Burger burger = new Burger();
        burger.setBuns(bun("Флюоресцентная булка R2-D3", 988));
        burger.addIngredient(ingredient(IngredientType.SAUCE, "Соус Spicy-X", 90));
        burger.addIngredient(ingredient(IngredientType.FILLING, "Биокотлета из марсианской Магнолии", 424));

        float expected = 2 * 988 + 90 + 424;
        assertEquals(expected, burger.getPrice());
    }

    @Test
    @DisplayName("addIngredient: добавляет в конец и сохраняет порядок")
    void addIngredient_appendsAndPreservesOrderTest(){
        Burger burger = new Burger();
        burger.setBuns(bun("Флюоресцентная булка R2-D3", 988));
        Ingredient a = ingredient(IngredientType.SAUCE, "Соус Spicy-X", 90);
        Ingredient b = ingredient(IngredientType.FILLING, "Биокотлета из марсианской Магнолии", 424);

        burger.addIngredient(a);
        burger.addIngredient(b);

        assertEquals(List.of(a,b), burger.ingredients);
    }

    @Test
    @DisplayName("removeIngredient: удаляет по индексу и сдвигает элементы")
    void removeIngredient_removesByIndexTest(){
        Burger burger = new Burger();
        burger.setBuns(bun("Флюоресцентная булка R2-D3", 988));
        Ingredient a = ingredient(IngredientType.SAUCE, "Соус Spicy-X", 90);
        Ingredient b = ingredient(IngredientType.FILLING, "Биокотлета из марсианской Магнолии", 424);
        Ingredient c = ingredient(IngredientType.SAUCE, "Соус традиционный галактический", 15);

        burger.addIngredient(a);
        burger.addIngredient(b);
        burger.addIngredient(c);

        burger.removeIngredient(1);

        assertEquals(2, burger.ingredients.size());
        assertEquals(a, burger.ingredients.get(0));
        assertEquals(c, burger.ingredients.get(1));
    }

    @Test
    @DisplayName("moveIngredient: перемещает элемент на новую позицию, сохраняя порядок остальных")
    void moveIngredient_movesToNewIndexTest(){
        Burger burger = new Burger();
        burger.setBuns(bun("Флюоресцентная булка R2-D3", 988));
        Ingredient a = ingredient(IngredientType.SAUCE, "Соус Spicy-X", 90);
        Ingredient b = ingredient(IngredientType.FILLING, "Биокотлета из марсианской Магнолии", 424);
        Ingredient c = ingredient(IngredientType.SAUCE, "Соус традиционный галактический", 15);

        burger.addIngredient(a);
        burger.addIngredient(b);
        burger.addIngredient(c);

        burger.moveIngredient(0,2);

        assertEquals(List.of(b,c,a), burger.ingredients);
    }

    @ParameterizedTest(name = "Чек для булки '{0}' с ценой {1}")
    @CsvSource({
            "Флюоресцентная булка R2-D3, 988",
            "Краторная булка N-200i, 1255"
    })
    @DisplayName("getReceipt: формат чека — заголовок, строки ингредиентов, подвал и итоговая цена")
    void getReceipt_formatsOutputTest(String bunName, int bunPrice){
        Burger burger = new Burger();
        burger.setBuns(bun(bunName, bunPrice));
        Ingredient s = ingredient(IngredientType.SAUCE, "Соус Spicy-X", 90);
        Ingredient f = ingredient(IngredientType.FILLING, "Биокотлета из марсианской Магнолии", 424);
        burger.addIngredient(s);
        burger.addIngredient(f);

        String receipt = burger.getReceipt();

        String expected = String.format("(==== %s ====)%n", bunName) +
                String.format("= %s %s =%n", s.getType().toString().toLowerCase(), s.getName()) +
                String.format("= %s %s =%n", f.getType().toString().toLowerCase(), f.getName()) +
                String.format("(==== %s ====)%n", bunName) +
                String.format("%nPrice: %f%n", 2 * bunPrice + s.getPrice() + f.getPrice());

        assertEquals(expected, receipt);
        System.out.println(receipt);
    }

    @Test
    @DisplayName("getPrice: обрабатывает бургер только с булками (без ингредиентов)")
    void getPrice_onlyBunsTest(){
        Burger burger = new Burger();
        burger.setBuns(bun("Флюоресцентная булка R2-D3", 988f));
        assertEquals(1976f, burger.getPrice());
    }

    @Mock
    private Bun mockedBun;

    @Mock
    private Ingredient mockedSauce;

    @Mock
    private Ingredient mockedFilling;

    @Test
    @DisplayName("getPrice: использует внешние зависимости ингредиентов (моки через Mockito)")
    void getPrice_withMockitoStubsTest(){
        Burger burger = new Burger();
        when(mockedBun.getPrice()).thenReturn(988f);
        burger.setBuns(mockedBun);

        when(mockedSauce.getPrice()).thenReturn(90f);
        when(mockedFilling.getPrice()).thenReturn(424f);

        burger.addIngredient(mockedSauce);
        burger.addIngredient(mockedFilling);

        assertEquals(988f * 2 + 90f + 424f, burger.getPrice());
        verify(mockedBun, times(1)).getPrice();
        verify(mockedSauce, times(1)).getPrice();
        verify(mockedFilling, times(1)).getPrice();
    }
}
