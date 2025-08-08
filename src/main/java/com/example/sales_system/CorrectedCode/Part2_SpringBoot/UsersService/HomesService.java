package com.example.sales_system.CorrectedCode.Part2_SpringBoot.UsersService;

import com.example.sales_system.CorrectedCode.Part2_SpringBoot.DTOS.CreateHomeRequestDTO;
import com.example.sales_system.CorrectedCode.Part2_SpringBoot.entity.HomeEntity;
import com.example.sales_system.CorrectedCode.Part2_SpringBoot.entity.UserEntity;
import com.example.sales_system.CorrectedCode.Part2_SpringBoot.repository.HomeRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class HomesService {
    private final HomeRepository homeRepository;
    private final UsersService usersService;

    public HomeEntity createHome(CreateHomeRequestDTO dto) {
        UserEntity user = usersService.findByUsername(dto.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        HomeEntity home = new HomeEntity();
        home.setName(dto.getName());
        home.setAddressLine1(dto.getAddressLine1());
        home.setAddressLine2(dto.getAddressLine2());
        home.setAddressLine3(dto.getAddressLine3());

        home.getUsers().add(user);
        return homeRepository.save(home);
    }
    public List<HomeEntity> getAllHomes() {
        return homeRepository.findAll();
    }

}
