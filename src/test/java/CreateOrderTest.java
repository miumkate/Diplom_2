import io.qameta.allure.Description;
import io.restassured.response.ValidatableResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.List;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CreateOrderTest {

    private OrderApi orderApi;
    private UserApi userApi;

    @BeforeEach
    public void setup(){
        orderApi = new OrderApi();
        userApi = new UserApi();
    }


    static Stream<Arguments> createOrderDataSet() {

        IngredientApi ingredientApi = new IngredientApi();
        List<ModelIngredients> ingredientsGood = ingredientApi.getIngredients();
        return Stream.of(
                Arguments.of(ingredientApi.getIncorrectBurger(ingredientsGood),500),         //с неверным хешем ингредиентов
                Arguments.of(ingredientApi.getEmptyBurger(),400), // без ингредиентов
                Arguments.of(ingredientApi.getCorrectBurger(ingredientsGood),200) //с ингредиентами,
        );
    }

    @ParameterizedTest
    @MethodSource("createOrderDataSet")
    @Description("Создание заказа без авторизации")
    public  void  createOrderTest(String[] burger,int expectedCode){

        ValidatableResponse response = orderApi.createOrder(new ModelOrder(burger));
        assertEquals(expectedCode,response.extract().statusCode(),"Коды ответов не совпали.");
    }


    @ParameterizedTest
    @MethodSource("createOrderDataSet")
    @Description("Создание заказа с авторизацией")
    public void createOrderWithToken(String[] burger,int expectedCode){

        ValidatableResponse response = userApi.loginUser(userApi.getExistingUser());
        response.assertThat().statusCode(200);
        String token = userApi.clearToken(response.extract().jsonPath().getString("accessToken"));

        response = orderApi.createOrder(new ModelOrder(burger),token);
        assertEquals(expectedCode,response.extract().statusCode(),"Коды ответов не совпали.");
    }

}
