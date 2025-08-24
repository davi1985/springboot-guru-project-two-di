package sarahcode.springframework.project_two.controllers;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import sarahcode.springframework.project_two.services.GreetingService;

@Controller
public class ConstructorInjectedController {

    private final GreetingService grettingService;

    public ConstructorInjectedController(@Qualifier("greetingServiceImpl") GreetingService grettingService) {
        this.grettingService = grettingService;
    }

    public String sayHello() {
        return grettingService.sayGreeting();
    }
}
