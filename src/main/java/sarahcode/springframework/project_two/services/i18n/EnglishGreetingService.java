package sarahcode.springframework.project_two.services.i18n;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import sarahcode.springframework.project_two.services.GreetingService;

@Profile({"EN", "default"})
@Service("i18NService")
public class EnglishGreetingService implements GreetingService {

    @Override
    public String sayGreeting() {
        return "Hello World - English";
    }
}
