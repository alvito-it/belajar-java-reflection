package alvitogamestore.reflection;

import alvitogamestore.reflection.data.Person;
import org.junit.jupiter.api.Test;

public class SuperClassTest {
    @Test
    void getSuperClass() {
        Class<Person> personClass = Person.class;
        System.out.println(personClass.getName());

        Class<? super Person> objectClass = personClass.getSuperclass();
        System.out.println(objectClass.getName());

        Class<? super Person> nullClass = objectClass.getSuperclass();
        System.out.println(nullClass);
    }
}
