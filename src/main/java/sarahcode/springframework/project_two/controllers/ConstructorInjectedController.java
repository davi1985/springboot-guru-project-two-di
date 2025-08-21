package sarahcode.springframework.project_two.controllers;

import org.springframework.stereotype.Controller;
import sarahcode.springframework.project_two.services.GrettingService;

@Controller
public class ConstructorInjectedController {

    private final GrettingService grettingService;

    public ConstructorInjectedController(GrettingService grettingService) {
        this.grettingService = grettingService;
    }

    public String sayHello() {
        return grettingService.sayGreeting();
    }
}
