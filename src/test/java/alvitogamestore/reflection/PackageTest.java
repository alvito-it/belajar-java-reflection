package alvitogamestore.reflection;

import alvitogamestore.reflection.data.Person;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

public class PackageTest {
    @Test
    void getPackage() {
        Class<Person> personClass = Person.class;

        // System.out.println(personClass.getPackageName());

        Package personClassPackage = personClass.getPackage();

        System.out.println(personClassPackage.getName());
        System.out.println(Arrays.toString(personClassPackage.getAnnotations()));
    }
}
