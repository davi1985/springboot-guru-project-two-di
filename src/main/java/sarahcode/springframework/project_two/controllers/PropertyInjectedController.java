package sarahcode.springframework.project_two.controllers;

import sarahcode.springframework.project_two.services.GrettingService;

public class PropertyInjectedController {

    GrettingService grettingService;

    public String sayHello() {
        return grettingService.sayGreeting();
    }
}
