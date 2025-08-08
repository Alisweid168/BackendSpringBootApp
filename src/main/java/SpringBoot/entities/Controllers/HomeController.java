package SpringBoot.entities.Controllers;

import SpringBoot.entities.DTO.UserDTO;
import SpringBoot.entities.Services.HomesService;
import SpringBoot.entities.Services.UserService;
import SpringBoot.entities.User;
import com.example.sales_system.entity.Client;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    private UserService userService;
    private HomesService homesService;

//    @PostMapping
//    public Client createUser(@RequestBody UserDTO UserDto) {
//        User user = new User();
//
//        return userService.createClient(user);
//    }
//    @PostMapping
//    public Boolean createHome(@RequestBody UserDTO UserDto) {
//        User user = new User();
//
//        return homesService.createHome(UserDto);
//
//    }


}
