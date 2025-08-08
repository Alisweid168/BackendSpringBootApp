package SpringBoot.entities.Services;

import SpringBoot.entities.DTO.UserDTO;
import SpringBoot.entities.User;
import SpringBoot.entities.repositories.UserRepository;
import com.example.sales_system.entity.Client;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

public class UserService {

    @Autowired
    private UserRepository userRepository;
    public List<User> getAllClients() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }
    public Boolean getUserByName(User user){
        List<User> userlist= userRepository.findAll();
        for(int i=0;i<userlist.size();i++){
            if(user.getUserName()==userlist.get(i).getUserName()){
                return true;
            }
        }
        return false;
    }



//    public Boolean createClient(UserDTO userDTO) throws Exception {
//       int id =userDTO.getId();
//       if(getUserById((Long)id)==false){
//           return false;
//       }
//       User user = new User();
//       user.setUserName(user.getUserName());
//       userRepository.save(user);
//        return null;
//    }



}
