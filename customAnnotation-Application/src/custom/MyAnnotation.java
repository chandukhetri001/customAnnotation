package custom;

import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface MyAnnotation {
    String author() default "Unknown";
    String date();
    int version() default 1;
}
