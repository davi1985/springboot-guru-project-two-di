package sarahcode.springframework.project_two;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ConfigurableApplicationContext;
import sarahcode.springframework.project_two.controllers.MyController;

@SpringBootTest
class ProjectTwoApplicationTests {

    @Autowired
    ConfigurableApplicationContext applicationContext;

    @Autowired
    MyController myController;

    @Test
    void testAutoWiredOfController() {
        System.out.println(myController.sayHello());
    }

    @Test
    void testGetControllerFromCtx() {
        MyController controller = applicationContext.getBean(MyController.class);
        System.out.println(controller.sayHello());
    }

    @Test
    void contextLoads() {
    }
}
