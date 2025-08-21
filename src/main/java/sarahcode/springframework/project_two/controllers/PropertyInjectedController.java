package sarahcode.springframework.project_two.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import sarahcode.springframework.project_two.services.GrettingService;

@Controller
public class PropertyInjectedController {

    @Autowired
    GrettingService grettingService;

    public String sayHello() {
        return grettingService.sayGreeting();
    }
}
