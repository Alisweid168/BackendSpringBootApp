package SpringBoot.entities.DTO;

import SpringBoot.entities.User;
import lombok.Data;

import java.util.List;

@Data
public class UserDTO {
    private int id;
    private String username;
    private List<User> users;
}
