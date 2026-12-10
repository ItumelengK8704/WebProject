
package TestData;

import com.github.javafaker.Faker;
import java.util.UUID;

public class GenerateTestData {

    private final Faker faker = new Faker();

    public String generateFirstName() {

        return faker.name().firstName();
    }

    public String generateLastName() {

        return faker.name().lastName();
    }

    public String generateEmail(String firstName, String lastName) {

        return (firstName + "." + lastName)
                .toLowerCase(java.util.Locale.ROOT)
                + "@example.com";
    }

    public String generatePassword() {

        return "Aa@9" + faker.internet().password(8, 12);
    }
}
