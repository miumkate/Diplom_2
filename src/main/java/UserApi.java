import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class UserApi extends HttpClient {

    private static final String PATH_REGISTER_USER = "api/auth/register";
    private static final String PATH_LOGIN_USER = "api/auth/login";
    private static final String PATH_PROFILE_USER = "api/auth/user";

    private GeneratedData dataUser;
    private ModelUser newUser;
    private ValidatableResponse response;

    @Step("Создание пользователя")
    public ValidatableResponse registerUser(ModelUser user){
        return doPostRequest(PATH_REGISTER_USER,user);
    }

    @Step("Авторизация пользователя")
    public ValidatableResponse loginUser(ModelUser user){
        return doPostRequest(PATH_LOGIN_USER,user);
    }

    @Step("Получить данные пользователя")
    public ValidatableResponse getUserProfile(String token){
        return doGetRequest(PATH_PROFILE_USER,token);
    }

    @Step("Удалить пользователя")
    public ValidatableResponse deleteUser(String token){
        return doDeleteRequest(PATH_PROFILE_USER,token);
    }

    @Step("Изменить данные пользователя")
    public ValidatableResponse patchUser(String body,String token){
        return doPatchRequest(PATH_PROFILE_USER,body,token);
    }

    @Step("Изменить данные пользователя")
    public ValidatableResponse patchUserWithoutToken(String body){
        return doPatchRequest(PATH_PROFILE_USER,body);
    }

    public String clearToken(String token){
        return token.substring("Bearer ".length());
    }

    @Step
    public ModelUser getExistingUser(){
        dataUser = new GeneratedData();
        newUser = dataUser.getExistingUser();
        return newUser;
    }

    @Step
    public String registerAndGetUserToken(){
        dataUser = new GeneratedData();
        newUser = dataUser.getNewUser();
        response = registerUser(newUser);
        response.assertThat().statusCode(200);
        String token = response.extract().jsonPath().getString("accessToken");
        return clearToken(token);
    }

    @Step
    public void deleteUserAndCheck(String token){
        response = deleteUser(token);
        response.assertThat().statusCode(202);
        String message = response.extract().jsonPath().getString("message");
        assertEquals("User successfully removed", message);

    }
}
