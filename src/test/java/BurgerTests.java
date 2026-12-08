import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;
import praktikum.IngredientType;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;

@RunWith(MockitoJUnitRunner.class)
public class BurgerTests {

    private Burger burger;

    @Mock
    Bun bun;

    @Mock
    Ingredient ingredient;

    @Before
    public void setUp() {
        burger = new Burger();
    }

    @Test
    public void setBunsTest() {
        burger.setBuns(bun);

        assertSame(bun, burger.bun);
    }

    @Test
    public void addIngredientTest() {
        burger.addIngredient(ingredient);

        assertEquals(List.of(ingredient), burger.ingredients);
    }

    @Test
    public void removeIngredientTest() {
        Ingredient firstIngredient = Mockito.mock(Ingredient.class);
        Ingredient secondIngredient = Mockito.mock(Ingredient.class);

        burger.addIngredient(firstIngredient);
        burger.addIngredient(secondIngredient);

        burger.removeIngredient(0);

        assertEquals(List.of(secondIngredient), burger.ingredients);
    }

    @Test
    public void moveIngredientTest() {
        Ingredient first = Mockito.mock(Ingredient.class);
        Ingredient second = Mockito.mock(Ingredient.class);
        Ingredient third = Mockito.mock(Ingredient.class);

        burger.addIngredient(first);
        burger.addIngredient(second);
        burger.addIngredient(third);

        burger.moveIngredient(0, 2);

        assertEquals(List.of(second, third, first), burger.ingredients);
    }

    @Test
    public void getPriceFloatingTest() {
        float bunPrice = 3.55f;
        float ingredientPrice = 3.88f;

        Mockito.when(bun.getPrice()).thenReturn(bunPrice);
        Mockito.when(ingredient.getPrice()).thenReturn(ingredientPrice);

        burger.setBuns(bun);
        burger.addIngredient(ingredient);

        float expectedPrice = bunPrice * 2 + ingredientPrice;

        assertEquals(expectedPrice, burger.getPrice(), 0.001f);
    }

    @Test
    public void getReceiptTest() {
        Mockito.when(bun.getName()).thenReturn("Чёрная булочка");
        Mockito.when(bun.getPrice()).thenReturn(100f);

        Mockito.when(ingredient.getName()).thenReturn("Кетчуп");
        Mockito.when(ingredient.getType()).thenReturn(IngredientType.SAUCE);
        Mockito.when(ingredient.getPrice()).thenReturn(20f);

        burger.setBuns(bun);
        burger.addIngredient(ingredient);

        String expectedReceipt = String.format(
                "(==== Чёрная булочка ====)%n" +
                        "= sauce Кетчуп =%n" +
                        "(==== Чёрная булочка ====)%n" +
                        "%nPrice: %f%n",
                220f
        );

        assertEquals(expectedReceipt, burger.getReceipt());
    }
}
