package sarahcode.springframework.project_two.services;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Primary
@Service
public class GrettingServicePrimary implements GrettingService{

    @Override
    public String sayGreeting() {
        return "Hello from the PRIMARY Bean";
    }
}
