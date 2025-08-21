package sarahcode.springframework.project_two.services;

public class GrettingServiceImpl implements GrettingService {

    @Override
    public String sayGreeting() {
        return "Hello World - From the Gretting Service";
    }
}
