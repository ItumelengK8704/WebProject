package TestData;

import com.github.javafaker.Faker;

public class GenerateTestData {

    Faker faker = new Faker();


    String firstName = faker.name().firstName();
    String lastName = faker.name().lastName();
    String email = firstName+lastName+"@gmail.com";



}
