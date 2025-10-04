package alvitogamestore.reflection.validation;

import alvitogamestore.reflection.annotation.NotBlank;
import alvitogamestore.reflection.data.Person;

import java.lang.reflect.Field;

public class Validator {
    public static void validateNotBlank(Person person) throws IllegalAccessException {
        // Get class
        Class<? extends Person> personClass = person.getClass();

        // Get all fields
        Field[] fields = personClass.getDeclaredFields();

        // Iterate each field
        for (Field field : fields) {
            // Get NotBlank annotation
            NotBlank notBlank = field.getAnnotation(NotBlank.class);

            // Check if @NotBlank is existed
            if(notBlank != null) {
                // Get field value
                field.setAccessible(true);
                String value = String.valueOf(field.get(person));

                // Remove whitespace in value if @NotBlank is true
                if (!notBlank.allowEmptyString()) value = value.trim();

                // Check if value is null or empty string
                if(value == null || value.equals("")) {
                    // Throw error
                    throw new RuntimeException("Field: " + field.getName() + " must not blank");
                }
            }
        }
    }
}
