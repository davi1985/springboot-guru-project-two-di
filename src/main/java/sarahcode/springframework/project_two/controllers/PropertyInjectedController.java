package sarahcode.springframework.project_two.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import sarahcode.springframework.project_two.services.GreetingService;

@Controller
public class PropertyInjectedController {

    @Qualifier("propertyGreetingService")
    @Autowired
    GreetingService grettingService;

    public String sayHello() {
        return grettingService.sayGreeting();
    }
}
