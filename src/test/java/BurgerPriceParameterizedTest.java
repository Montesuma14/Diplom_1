import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mockito;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;

import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.when;

@RunWith(Parameterized.class)
public class BurgerPriceParameterizedTest {

    private final float bunPrice;
    private final float[] ingredientPrices;
    private final float expectedPrice;

    public BurgerPriceParameterizedTest(
            float bunPrice,
            float[] ingredientPrices,
            float expectedPrice) {
        this.bunPrice = bunPrice;
        this.ingredientPrices = ingredientPrices;
        this.expectedPrice = expectedPrice;
    }

    @Parameterized.Parameters(name = "Test {index}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {10f, new float[]{5f}, 25f},
                {100f, new float[]{20f, 30f}, 250f},
                {0f, new float[]{}, 0f}
        });
    }

    @Test
    public void getPriceParameterizedTest() {
        Burger burger = new Burger();

        Bun bun = Mockito.mock(Bun.class);
        when(bun.getPrice()).thenReturn(bunPrice);

        burger.setBuns(bun);

        for (float price : ingredientPrices) {
            Ingredient ingredient = Mockito.mock(Ingredient.class);
            when(ingredient.getPrice()).thenReturn(price);
            burger.addIngredient(ingredient);
        }

        assertEquals(expectedPrice, burger.getPrice(), 0.001f);
    }
}
