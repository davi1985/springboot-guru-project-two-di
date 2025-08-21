package sarahcode.springframework.project_two.controllers;

import org.springframework.stereotype.Controller;
import sarahcode.springframework.project_two.services.GrettingService;
import sarahcode.springframework.project_two.services.GrettingServiceImpl;

@Controller
public class MyController {

    private final GrettingService grettingService;

    public MyController() {
        this.grettingService = new GrettingServiceImpl();
    }

    public String sayHello() {
        System.out.println("I'm in the MyController class");
        return grettingService.sayGreeting();
    }
}