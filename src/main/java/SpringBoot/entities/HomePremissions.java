package SpringBoot.entities;

import org.springframework.context.annotation.Bean;

import java.util.ArrayList;
import java.util.List;

public class HomePremissions {

    private HomePremissions homePremissions;
    private Bean home;
    private Home DefaultHome;

    public List<String> getDefaultHomePermissions(){
        List<String> premissions=new ArrayList<>();
        premissions.add("premssion1");
        return premissions;
    }

    private HomePremissions() {

    }
    public HomePremissions getInstance(){
        return this.homePremissions;
    }
}
