package SpringBoot.entities.Config;

import SpringBoot.entities.HomePremissions;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class configuration {


    private HomePremissions homePremissions;

    public HomePremissions Configure(){
        return homePremissions;
    }

}
