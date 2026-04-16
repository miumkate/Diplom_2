import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;



public class OrderApi extends HttpClient{

    private static final String PATH_ORDERS = "/api/orders";
    private static final String PATH_ALL_ORDERS = "/api/orders/all";

    @Step("Создание заказа")
    public ValidatableResponse createOrder(ModelOrder order){
        return doPostRequest(PATH_ORDERS,order);
    }

    @Step("Создание заказа с токеном")
    public ValidatableResponse createOrder(ModelOrder order, String token){
        return doPostRequest(PATH_ORDERS,order,token);
    }

    @Step("Получение заказа")
    public ValidatableResponse getOrder(String token){
        return doGetRequest(PATH_ORDERS,token);
    }

    @Step("Получение заказа")
    public ValidatableResponse getAllOrder(){
        return doGetRequest(PATH_ALL_ORDERS);
    }
}
