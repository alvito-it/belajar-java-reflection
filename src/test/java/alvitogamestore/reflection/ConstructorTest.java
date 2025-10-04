package alvitogamestore.reflection;

import alvitogamestore.reflection.data.Person;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

public class ConstructorTest {
    @Test
    void getConstructors() {
        Class<Person> personClass = Person.class;

        Constructor<?>[] constructors = personClass.getDeclaredConstructors();

        for (Constructor<?> constructor : constructors) {
            System.out.println(constructor.getName());
            System.out.println(Arrays.toString(constructor.getParameterTypes()));
            System.out.println("=====================");
        }
    }

    @Test
    void createObject() throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        Class<Person> personClass = Person.class;

        Constructor<Person> constructor = personClass.getConstructor();
        Constructor<Person> constructorParameters = personClass.getConstructor(String.class, String.class);

        // Person person = new Person();
        Person person1 = constructor.newInstance();
        Person person2 = constructorParameters.newInstance("Muhammad Alvito", "Madisyahputra");

        System.out.println(person1);
        System.out.println(person2);
    }
}
