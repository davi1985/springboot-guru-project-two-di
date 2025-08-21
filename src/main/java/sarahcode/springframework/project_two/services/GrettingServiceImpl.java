package sarahcode.springframework.project_two.services;

import org.springframework.stereotype.Service;

@Service
public class GrettingServiceImpl implements GrettingService {

    @Override
    public String sayGreeting() {
        return "Hello World - From the Gretting Service";
    }
}
