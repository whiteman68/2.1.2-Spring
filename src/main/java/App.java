import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext cont =
                new AnnotationConfigApplicationContext(AppConfig.class);

        HelloWorld hello1 = cont.getBean(HelloWorld.class);
        HelloWorld hello2 = cont.getBean(HelloWorld.class);

        Cat cat1 = cont.getBean("cat", Cat.class);
        Cat cat2 = cont.getBean("cat", Cat.class);

        System.out.println(hello1 == hello2);
        System.out.println(cat1 == cat2);
    }
}