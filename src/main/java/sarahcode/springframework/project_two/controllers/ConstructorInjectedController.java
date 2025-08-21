package sarahcode.springframework.project_two.controllers;

import sarahcode.springframework.project_two.services.GrettingService;

public class ConstructorInjectedController {

    private final GrettingService grettingService;

    public ConstructorInjectedController(GrettingService grettingService) {
        this.grettingService = grettingService;
    }

    public String sayHello() {
        return grettingService.sayGreeting();
    }
}
