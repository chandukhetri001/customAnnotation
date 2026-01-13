import custom.MyAnnotation;


public class CustomAnnotationDemo {
    @MyAnnotation(author = "Chandu", date = "2026-01-13", version = 2)
    public void myMethod() {
        System.out.println("This is a method with custom annotation.");
    }

    public static void main(String[] args) throws Exception {
        CustomAnnotationDemo obj = new CustomAnnotationDemo();

        java.lang.reflect.Method method = obj.getClass().getMethod("myMethod");

        if (method.isAnnotationPresent(MyAnnotation.class)) {
            MyAnnotation annotation = method.getAnnotation(MyAnnotation.class);
            System.out.println("Author: " + annotation.author());
            System.out.println("Date: " + annotation.date());
            System.out.println("Version: " + annotation.version());
        }

        obj.myMethod();
    }
}
