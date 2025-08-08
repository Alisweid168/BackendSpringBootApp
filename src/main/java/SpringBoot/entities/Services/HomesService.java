package SpringBoot.entities.Services;

import SpringBoot.entities.DTO.HomeDTO;
import SpringBoot.entities.DTO.UserDTO;
import SpringBoot.entities.Home;
import SpringBoot.entities.User;
import SpringBoot.entities.repositories.HomeRepository;
import SpringBoot.entities.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class HomesService {

    @Autowired
    private HomeRepository homeRepository;
    private UserRepository userRepository;


    public List<Home> getAllClients() {
        return homeRepository.findAll();
    }






    public Optional<Home> getUserById(Long id) {
        return homeRepository.findById(id);
    }
    public Boolean getUserByName(HomeDTO home){
        List<Home> userlist= homeRepository.findAll();
        for(int i=0;i<userlist.size();i++){
            if(home.getName()==userlist.get(i).getName()){
                return true;
            }
        }
        return false;
    }



//    public Boolean createHome(UserDTO userDTO) {
//        Home homeUser= new Home();
//        homeUser.setName("Home");
//        homeUser.setAddressline1("Addressline 1");
//        List<User> homearray =new ArrayList<>();
//        User user=new User();
//        user.setUserName(userDTO.getUsername());
//        homearray.add(user);
//        homeUser.setUser(homearray);
//    }


}
