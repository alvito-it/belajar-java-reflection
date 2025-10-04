package alvitogamestore.reflection;

import alvitogamestore.reflection.data.Data;
import alvitogamestore.reflection.data.Person;
import org.junit.jupiter.api.Test;

import java.lang.reflect.*;
import java.util.Arrays;
import java.util.List;

public class ParameterizedTypeTest {
    @Test
    void parameterizedField() throws NoSuchFieldException {
        Class<Person> personClass = Person.class;

        Field hobbies = personClass.getDeclaredField("hobbies");
        hobbies.setAccessible(true);

        System.out.println(hobbies.getType());

        Type type = hobbies.getGenericType();
        System.out.println(type.getClass());

        if(type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            System.out.println(parameterizedType.getRawType());
            System.out.println(parameterizedType.getOwnerType());
            System.out.println(Arrays.toString(parameterizedType.getActualTypeArguments()));
        }
    }

    @Test
    void parameterizedReturnType() throws NoSuchMethodException {
        Class<Person> personClass = Person.class;

        Method getHobbies = personClass.getDeclaredMethod("getHobbies");

        System.out.println(getHobbies.getReturnType());

        Type type = getHobbies.getGenericReturnType();
        System.out.println(type.getClass());

        if(type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            System.out.println(parameterizedType.getRawType());
            System.out.println(parameterizedType.getOwnerType());
            System.out.println(Arrays.toString(parameterizedType.getActualTypeArguments()));
        }
    }

    @Test
    void parameterizedParameterType() throws NoSuchMethodException {
        Class<Person> personClass = Person.class;

        Method getHobbies = personClass.getDeclaredMethod("setHobbies", List.class);

        Type[] types = getHobbies.getGenericParameterTypes();

        for (Type type : types) {
            System.out.println(type.getClass());

            if(type instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                System.out.println(parameterizedType.getRawType());
                System.out.println(parameterizedType.getOwnerType());
                System.out.println(Arrays.toString(parameterizedType.getActualTypeArguments()));
            }
        }
    }

    @Test
    void typeVariable() {
        Class<Data> dataClass = Data.class;

        TypeVariable<Class<Data>>[] typeParameters = dataClass.getTypeParameters();

        for (TypeVariable<Class<Data>> parameter : typeParameters) {
            System.out.println(parameter.getName());
            System.out.println(Arrays.toString(parameter.getBounds()));
            System.out.println(Arrays.toString(parameter.getAnnotatedBounds()));
            System.out.println(parameter.getGenericDeclaration());
        }
    }
}
