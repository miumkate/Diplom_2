import io.qameta.allure.Description;
import io.restassured.response.ValidatableResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CreateUserTest {

    private UserApi userApi;
    private GeneratedData dataUser;
    private String token;

    @BeforeEach
    public void setup(){
        userApi = new UserApi();
        dataUser = new GeneratedData();
    }

    @Test
    @Description("Создание уникального пользователя")
    public  void  createUserTest(){
        ValidatableResponse response = userApi.registerUser(dataUser.getNewUser());
        response.assertThat().statusCode(200);
        token = response.extract().jsonPath().getString("accessToken");
        token = userApi.clearToken(token);

        try {
            response = userApi.deleteUser(token);
            assertEquals(
                    "User successfully removed",
                    response.extract().jsonPath().getString("message"),
                    "Возможно пользователь не удален."
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Произошло исключение: " + e.getMessage());
        }


    }

    static Stream<Arguments> createUserDataSet() {
        GeneratedData dataUser = new GeneratedData();
        return Stream.of(
                Arguments.of(dataUser.getExistingUser(),403,"User already exists"),
                Arguments.of(dataUser.getEmptyUser(),403,"Email, password and name are required fields"),
                Arguments.of(dataUser.getIncompleteUser(),403,"Email, password and name are required fields")
        );
    }

    @ParameterizedTest
    @MethodSource("createUserDataSet")
    @Description("Создание пользователя без обязательного поля")
    public  void  createIncompleteUserTest(ModelUser user,int expectedCode, String expectedMessage){
        ValidatableResponse response = userApi.registerUser(user);
        assertEquals(expectedCode,response.extract().statusCode(),"Несовпали коды");
        assertEquals(expectedMessage,response.extract().jsonPath().getString("message"),"Несовпали сообщения об ошибке");
    }
}

