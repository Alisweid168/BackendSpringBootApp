package SpringBoot.entities.repositories;

import SpringBoot.entities.Home;
import org.springframework.data.jpa.repository.JpaRepository;

public interface  HomeRepository extends JpaRepository<Home,Long> {
}
