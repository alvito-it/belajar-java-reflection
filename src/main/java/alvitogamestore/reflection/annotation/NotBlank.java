package alvitogamestore.reflection.annotation;

import java.lang.annotation.*;

@Target({
        ElementType.FIELD
})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface NotBlank {
    boolean allowEmptyString() default false;
}
