import io.restassured.response.ValidatableResponse;
import org.junit.jupiter.api.Test;

public class GetUserOrdersTest {

    @Test
    public void getUserOrdersWithTokenTest(){
        OrderApi orderApi = new OrderApi();
        UserApi userApi = new UserApi();

        ValidatableResponse response = userApi.loginUser(userApi.getExistingUser());
        response.assertThat().statusCode(200);
        String token = userApi.clearToken(response.extract().jsonPath().getString("accessToken"));
        response = orderApi.getOrder(token);
        response.assertThat().statusCode(200);
    }

    @Test
    public void getUserOrdersWithoutTokenTest(){
        OrderApi orderApi = new OrderApi();
        ValidatableResponse response = orderApi.getAllOrder();
        response.assertThat().statusCode(200);
    }

}
