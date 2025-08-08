package SpringBoot.entities;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import lombok.Data;

import java.util.List;
@Data
public class Home {
    private int id;
    private String name;
    private String addressline1;
    private String addressline2;
    private String addressline3;
    @ManyToMany(mappedBy = "User", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    List<User> user;
}
