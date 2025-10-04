package alvitogamestore.reflection;

import alvitogamestore.reflection.data.Person;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class PrimitiveTypeTest {
    @Test
    void checkPrimitiveType() {
        Class<Integer> integerClass = int.class;
        Class<Long> longClass = long.class;
        Class<Boolean> booleanClass = boolean.class;

        System.out.println(integerClass.isPrimitive());
        System.out.println(longClass.isPrimitive());
        System.out.println(booleanClass.isPrimitive());
    }

    @Test
    void getField() throws NoSuchFieldException {
        Class<Person> personClass = Person.class;

        Field age = personClass.getDeclaredField("age");

        System.out.println(age.getType().isPrimitive());
    }

    @Test
    void getFieldValue() throws NoSuchFieldException, IllegalAccessException {
        Class<Person> personClass = Person.class;

        Field age = personClass.getDeclaredField("age");

        Person person = new Person();
        // person.setAge(22);

        age.setAccessible(true);
        age.setInt(person, 22);

        // System.out.println(person.getAge());
        System.out.println(age.getInt(person));
    }

    @Test
    void invokeMethodWithParameterPrimitiveType() throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Class<Person> personClass = Person.class;

        Method setAge = personClass.getDeclaredMethod("setAge", int.class);

        Person person = new Person();
        setAge.invoke(person, 22);

        System.out.println(person);
    }
}
