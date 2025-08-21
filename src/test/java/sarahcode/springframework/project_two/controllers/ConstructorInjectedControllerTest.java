package sarahcode.springframework.project_two.controllers;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import sarahcode.springframework.project_two.services.GrettingServiceImpl;

class ConstructorInjectedControllerTest {

    ConstructorInjectedController constructorInjectedController;

    @BeforeEach
    void setUp() {
        constructorInjectedController = new ConstructorInjectedController(
            new GrettingServiceImpl());

    }

    @Test
    void sayHello() {
        System.out.println(constructorInjectedController.sayHello());
    }
}