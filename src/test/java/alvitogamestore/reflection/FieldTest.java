package alvitogamestore.reflection;

import alvitogamestore.reflection.data.Person;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

public class FieldTest {
    @Test
    void getFields() {
        Class<Person> personClass = Person.class;

        Field[] fields = personClass.getDeclaredFields();

        for(Field field : fields) {
            System.out.println(field.getName() + ": " + field.getType().getName());
        }
    }

    @Test
    void getFieldValues() throws IllegalAccessException {
        Class<Person> personClass = Person.class;

        Field[] fields = personClass.getDeclaredFields();

        Person person1 = new Person("Muhammad Alvito", "Madisyahputra");

        for (Field field : fields) {
            field.setAccessible(true);
            String value = String.valueOf(field.get(person1));
            System.out.println(value);
        }
    }

    @Test
    void setFieldValues() throws IllegalAccessException {
        Class<Person> personClass = Person.class;

        Field[] fields = personClass.getDeclaredFields();

        Person person1 = new Person();

        for (Field field : fields) {
            field.setAccessible(true);

            if(field.getName().equals("firstName")) {
                field.set(person1, "Achmad"); // seperti person1.setFirstName("Achmad");
            } else {
                field.set(person1, "Mahyuddin"); // seperti person1.setLastName("Mahyuddin");
            }

//            String value = String.valueOf(field.get(person1));
//            System.out.println(value);
        }

        System.out.println("First name data-1: " + person1.getFirstName());
        System.out.println("Last name data-1: " + person1.getLastName());
    }
}
