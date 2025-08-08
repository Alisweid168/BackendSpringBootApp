package com.example.sales_system.CorrectedCode.Part2_SpringBoot.Controller;

import com.example.sales_system.CorrectedCode.Part2_SpringBoot.DTOS.CreateHomeRequestDTO;
import com.example.sales_system.CorrectedCode.Part2_SpringBoot.DTOS.CreateUserRequestDTO;
import com.example.sales_system.CorrectedCode.Part2_SpringBoot.UsersService.HomesService;
import com.example.sales_system.CorrectedCode.Part2_SpringBoot.UsersService.UsersService;
import com.example.sales_system.CorrectedCode.Part2_SpringBoot.entity.HomeEntity;
import com.example.sales_system.CorrectedCode.Part2_SpringBoot.entity.UserEntity;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class SmartHomeController {
    private final UsersService usersService;
    private final HomesService homesService;

    @PostMapping("/users")
    public ResponseEntity<UserEntity> createUser(@RequestBody @Valid CreateUserRequestDTO dto) {
        return ResponseEntity.ok(usersService.createUser(dto));
    }

    @PostMapping("/homes")
    public ResponseEntity<HomeEntity> createHome(@RequestBody @Valid CreateHomeRequestDTO dto) {
        return ResponseEntity.ok(homesService.createHome(dto));
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserEntity>> getAllUsers() {
        return ResponseEntity.ok(usersService.getAllUsers());
    }

    @GetMapping("/homes")
    public ResponseEntity<List<HomeEntity>> getAllHomes() {
        return ResponseEntity.ok(homesService.getAllHomes());
    }
}
