package sarahcode.springframework.project_two.controllers;

import sarahcode.springframework.project_two.services.GrettingService;

public class SetterInjectedController {

    private GrettingService grettingService;

    public void setGrettingService(
        GrettingService grettingService) {
        this.grettingService = grettingService;
    }

    public String sayHello() {
        return grettingService.sayGreeting();
    }
}
