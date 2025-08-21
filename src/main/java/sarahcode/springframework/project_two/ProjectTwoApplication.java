package sarahcode.springframework.project_two;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import sarahcode.springframework.project_two.controllers.MyController;

@SpringBootApplication
public class ProjectTwoApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ProjectTwoApplication.class,
            args);

        MyController controller = context.getBean(MyController.class);

        System.out.println("In Main method");
        System.out.println(controller.sayHello());
    }
}
