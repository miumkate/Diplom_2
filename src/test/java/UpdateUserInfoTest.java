import io.restassured.response.ValidatableResponse;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class UpdateUserInfoTest {

    private UserApi userApi;
    private GeneratedData dataUser;
    private ValidatableResponse response;
    private ModelUser newUser;
    private String token;

    @BeforeEach
    public void setup(){
        userApi = new UserApi();
        token = userApi.registerAndGetUserToken();
    }

    static Stream<Arguments> patchDataSet() {

        String jsonName = "{\"name\": \"Name+Kate.Patch\"}";
        String jsonPassword = "{\"password\": \"Password+Kate.Patch\"}";
        String jsonEmail = "{\"email\": \"katepotest.patch@gmail.com\"}";
        String jsonEmailExists = "{\"email\": \"" +
                "kandis.brekke@hotmail.com" +
                "\"}";

        return Stream.of(
                Arguments.of(jsonName,200),
                Arguments.of(jsonPassword,200),
                Arguments.of(jsonEmail,200),
                Arguments.of(jsonEmailExists,403)
        );
    }

    @ParameterizedTest
    @MethodSource("patchDataSet")
    public void patchUserDataTest(String patch, int code){

        response = userApi.patchUser(patch,token);
        assertEquals(code,response.extract().statusCode());
    }

    @ParameterizedTest
    @MethodSource("patchDataSet")
    public void patchUserDataWithoutTokenTest(String patch){

        response = userApi.patchUserWithoutToken(patch);
        assertEquals(401,response.extract().statusCode());
    }

    @AfterEach
    public void cleanup(){
        userApi.deleteUserAndCheck(token);
    }
}