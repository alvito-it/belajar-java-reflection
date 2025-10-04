package alvitogamestore.reflection;

import alvitogamestore.reflection.data.Person;
import alvitogamestore.reflection.validation.Validator;
import org.junit.jupiter.api.Test;

public class AnnotationTest {
    @Test
    void validateUsingAnnotation() throws IllegalAccessException {
        Person person = new Person("Muhammad Alvito", "Madisyahputra");
        Validator.validateNotBlank(person);
    }
}
