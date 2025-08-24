package sarahcode.springframework.project_two.services;

import org.springframework.stereotype.Service;

@Service("setterGreetingBean")
public class GreetingServiceGetterInjection implements GreetingService{

    @Override
    public String sayGreeting() {
        return "I'm Setting a Greeting";
    }
}
