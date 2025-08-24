package sarahcode.springframework.project_two.services.i18n;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import sarahcode.springframework.project_two.services.GreetingService;

@Profile("ES")
@Service("i18NService")
public class EspanishGreetingService implements GreetingService {

    @Override
    public String sayGreeting() {
        return "Hola Mundo - Spanish";
    }
}
