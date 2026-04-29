package com.contus.application.controller;




import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.contus.application.dto.LoginRequestDTO;
import com.contus.application.dto.LoginResponseDTO;
import com.contus.application.dto.SimplePageResponse;

import com.contus.application.service.LoginService;

@RestController
@RequestMapping("/api/logins")
public class LoginController {
	private final RabbitTemplate rabbitTemplate;



    private final LoginService service;

    public LoginController(LoginService service,RabbitTemplate rabbitTemplate) {
        this.service = service;
        this.rabbitTemplate = rabbitTemplate;
    }

    @PostMapping
    public LoginResponseDTO create(@Valid @RequestBody LoginRequestDTO dto) {

        // Step 1: Save user (existing logic)
        LoginResponseDTO response = service.create(dto);

        // Step 2: Send message to RabbitMQ ✅
        rabbitTemplate.convertAndSend("new_queue", dto.getEmail());

        // Step 3: Return response
        return response;
    }


    @GetMapping
    public SimplePageResponse<LoginResponseDTO> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return service.getAll(page, size);
    }


//gdhgdghfdhd
    @GetMapping("/{id}")
    public LoginResponseDTO getById(@PathVariable int id) {
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        service.delete(id);
        return "User Deleted Successfully";
    }
}
