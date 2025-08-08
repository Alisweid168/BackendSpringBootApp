package SpringBoot.entities.DTO;

import SpringBoot.entities.User;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;
@Data
public class HomeDTO {

    private int id;
    private String name;
    private String addressline1;
    private String addressline2;
    private String addressline3;
    List<User> user = new ArrayList<>();
}
