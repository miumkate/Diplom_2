import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class IngredientApi extends HttpClient {

    private static final String PATH_INGREDIENTS = "/api/ingredients";

    @Step("Получение ответа 'Список ингредиентов'")
    public ValidatableResponse getResponseIngredients(){
        return doGetRequest(PATH_INGREDIENTS);
    }

    @Step("Создать бургер")
    public String[] getCorrectBurger(List<ModelIngredients> ingredients){

        List<String> bunIds = getIdAllBuns(ingredients);
        List<String> sauseIds = getIdAllSauses(ingredients);
        List<String> fillingIds = getIdAllFilling(ingredients);

        String randomBunId = getRandomIngredientFromList(bunIds);
        String randomSauseId = getRandomIngredientFromList(sauseIds);
        String randomFillingId = getRandomIngredientFromList(fillingIds);

        return new String[]{randomBunId, randomSauseId, randomFillingId};
    }

    @Step("Создать бургер с с неверным хешем ингредиентов")
    public String[] getIncorrectBurger(List<ModelIngredients> ingredients){

        List<String> bunIds = getIdAllBuns(ingredients);
        List<String> fillingIds = getIdAllFilling(ingredients);

        String randomBunId = getRandomIngredientFromList(fillingIds);
        String randomFillingId = getRandomIngredientFromList(bunIds);

        return new String[]{randomBunId+randomBunId,  randomFillingId+randomFillingId};
    }

    @Step("Создать бургер с с неверным хешем ингредиентов")
    public String[] getEmptyBurger(){

        return new String[]{};
    }

    @Step("Получение списка ингредиентов")
    public List<ModelIngredients> getIngredients(){
        ValidatableResponse response = getResponseIngredients();
        response.assertThat().statusCode(200);
        return response.extract().jsonPath().getList("data",ModelIngredients.class);
    }

    @Step("Получение рандомного ингредиента из списка")
    public String getRandomIngredientFromList(List<String> newList){

        Random random = new Random();
        int index = random.nextInt(newList.size());
        return newList.get(index);
    }

    @Step("Получение всех булок")
    public List<String> getIdAllBuns(List<ModelIngredients> ingredients){
        List<String> buns = new ArrayList<>();
        for(ModelIngredients ingredient : ingredients){
            if(ingredient.getType().equals("bun")){
                buns.add(ingredient.getId());
            }
        }
        return buns;
    }

    @Step("Получение всех соусов")
    public List<String> getIdAllSauses(List<ModelIngredients> ingredients){
        List<String> sauses = new ArrayList<>();
        for(ModelIngredients ingredient : ingredients){
            if(ingredient.getType().equals("sauce")){
                sauses.add(ingredient.getId());
            }
        }
        return sauses;
    }

    @Step("Получение всех начинок")
    public List<String> getIdAllFilling(List<ModelIngredients> ingredients){
        List<String> fillings = new ArrayList<>();
        for(ModelIngredients ingredient : ingredients){
            if(ingredient.getType().equals("main")){
                fillings.add(ingredient.getId());
            }
        }
        return fillings;
    }
}
