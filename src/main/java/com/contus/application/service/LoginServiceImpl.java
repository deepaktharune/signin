package com.contus.application.service;





import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.server.ResponseStatusException;

import com.contus.application.dto.LoginRequestDTO;
import com.contus.application.dto.LoginResponseDTO;
import com.contus.application.dto.SimplePageResponse;
import com.contus.application.model.Login;
import com.contus.application.repository.LoginRepository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

@Service
@Validated
public class LoginServiceImpl implements LoginService {
	
	private final LoginRepository repository;


    public LoginServiceImpl(LoginRepository repository) {
        this.repository = repository;
    }

    
    
    
    
    @Override
    public LoginResponseDTO create(LoginRequestDTO dto) { // ✅ NO @Valid

        if (repository.existsByEmail(dto.getEmail())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Email already exists");
        }

        Login login = new Login();
        login.setName(dto.getName());
        login.setEmail(dto.getEmail());
        login.setPassword(dto.getPassword());

        return mapToResponse(repository.save(login));
    }


    
    @Override
    public SimplePageResponse<LoginResponseDTO> getAll(int page, int size) {

        PageRequest pageable = PageRequest.of(page, size);
        Page<Login> pageResult = repository.findAll(pageable);

        List<LoginResponseDTO> dtoList = pageResult
                .map(this::mapToResponse)
                .getContent();

        return new SimplePageResponse<>(
                dtoList,
                pageResult.getNumber(),
                pageResult.getTotalPages()
        );
    }


    @Override
    public LoginResponseDTO getById(int id) {
        Login login = repository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND, "User not found"));
        return mapToResponse(login);
    }

    @Override
    public void delete(int id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "User not found");
        }
        repository.deleteById(id);
       
    }

    private LoginResponseDTO mapToResponse(Login login) {
        LoginResponseDTO dto = new LoginResponseDTO();
        dto.setId(login.getId());
        dto.setName(login.getName());
        dto.setEmail(login.getEmail());
        return dto;
        
        
    }
}
