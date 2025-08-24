package sarahcode.springframework.project_two.controllers;

import org.springframework.stereotype.Controller;
import sarahcode.springframework.project_two.services.GreetingService;
import sarahcode.springframework.project_two.services.GreetingServiceImpl;

@Controller
public class MyController {

    private final GreetingService grettingService;

    public MyController() {
        this.grettingService = new GreetingServiceImpl();
    }

    public String sayHello() {
        System.out.println("I'm in the MyController class");
        return grettingService.sayGreeting();
    }
}