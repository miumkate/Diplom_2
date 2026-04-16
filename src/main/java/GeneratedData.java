import com.github.javafaker.Faker;

public class GeneratedData {

    String name = "Екатерина";
    String email = "miumka.lama@yandex.ru";
    String password = "St825bU_mi*la";

    Faker faker = new Faker();

    public ModelUser getNewUser(){
        return new ModelUser(
                faker.internet().emailAddress(),
                faker.internet().password(8,10),
                faker.name().firstName());
    }

    public ModelUser getExistingUser(){
        return new ModelUser(
                "miumka.lama+1@yandex.ru",
                "miumkalama1",
                "Kate Po"
        );
    }

    public ModelUser getEmptyUser(){
        return new ModelUser();
    }

    public ModelUser getIncompleteUser(){
        return new ModelUser(
                faker.internet().emailAddress(),
                faker.name().firstName());
    }


}
