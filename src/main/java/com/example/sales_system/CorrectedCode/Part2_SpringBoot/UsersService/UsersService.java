package com.example.sales_system.CorrectedCode.Part2_SpringBoot.UsersService;

import com.example.sales_system.CorrectedCode.Part2_SpringBoot.DTOS.CreateUserRequestDTO;
import com.example.sales_system.CorrectedCode.Part2_SpringBoot.entity.UserEntity;
import com.example.sales_system.CorrectedCode.Part2_SpringBoot.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class UsersService {
    private final UserRepository userRepository;

    public UserEntity createUser(CreateUserRequestDTO dto) {
        userRepository.findByUsername(dto.getUsername())
                .ifPresent(u -> { throw new RuntimeException("User already exists"); });

        UserEntity user = new UserEntity();
        user.setUsername(dto.getUsername());
        return userRepository.save(user);
    }

    public Optional<UserEntity> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
    public List<UserEntity> getAllUsers() {
        return userRepository.findAll();
    }
}
