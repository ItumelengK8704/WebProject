
package TestData;

import com.github.javafaker.Faker;
import java.util.UUID;

public class GenerateTestData {

    private final Faker faker = new Faker();

    public String generateFirstName() {

        String firstName;

        do {
            firstName = faker.name().firstName()
                    .replaceAll("[^a-zA-Z]", "");
        } while (firstName.length() < 2);

        return firstName;
    }

    public String generateLastName() {

        String lastName;

        do {
            lastName = faker.name().lastName()
                    .replaceAll("[^a-zA-Z]", "");
        } while (lastName.length() < 2);

        return lastName;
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
