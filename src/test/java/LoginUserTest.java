import io.qameta.allure.Description;
import io.restassured.response.ValidatableResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class LoginUserTest {

    private UserApi userApi;
    private GeneratedData dataUser;

    @BeforeEach
    public void setup(){
        userApi = new UserApi();
        dataUser = new GeneratedData();
    }

    @Test
    public void loginExistingUserTest(){
        ValidatableResponse response = userApi.loginUser(dataUser.getExistingUser());
        response.assertThat().statusCode(200);
        String token = response.extract().jsonPath().getString("accessToken");
        assertNotNull(token);
    }

    static Stream<Arguments> loginUserDataSet() {
        GeneratedData dataUser = new GeneratedData();
        return Stream.of(
                Arguments.of(dataUser.getNewUser(),401,"email or password are incorrect"),
                Arguments.of(dataUser.getEmptyUser(),401,"email or password are incorrect")
        );
    }

    @ParameterizedTest
    @MethodSource("loginUserDataSet")
    @Description("Логин некорректного пользователя")
    public  void  loginIncorrectUserTest(ModelUser user,int expectedCode, String expectedMessage){
        ValidatableResponse response = userApi.loginUser(user);
        assertEquals(expectedCode,response.extract().statusCode(),"Несовпали коды");
        assertEquals(expectedMessage,response.extract().jsonPath().getString("message"),"Ожидается другое сообщение об ошибке");
    }
}