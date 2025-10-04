package alvitogamestore.reflection;

import alvitogamestore.reflection.data.Person;
import org.junit.jupiter.api.Test;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

public class ParameterTest {
    @Test
    void getParameters() {
        Class<Person> personClass = Person.class;

        for (Method method : personClass.getDeclaredMethods()) {
            Parameter[] parameters = method.getParameters();
            System.out.println(method.getName());
            for (Parameter parameter : parameters) {
                System.out.println("Parameter Name: " + parameter.getName());
                System.out.println("Parameter Type: " + parameter.getType().getSimpleName());
            }
            System.out.println("=====================");
        }
    }

    @Test
    void invokeMethodWithParameters() throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Class<Person> personClass = Person.class;

        Method setFirstName = personClass.getDeclaredMethod("setFirstName", String.class);

        Person person = new Person();
        setFirstName.invoke(person, "Muhammad Alvito");

        System.out.println(person.getFirstName());
    }
}
