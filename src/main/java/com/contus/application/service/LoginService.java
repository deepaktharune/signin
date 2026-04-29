package com.contus.application.service;

import jakarta.validation.Valid;
import com.contus.application.dto.LoginRequestDTO;
import com.contus.application.dto.LoginResponseDTO;
import com.contus.application.dto.SimplePageResponse;




public interface LoginService {

    LoginResponseDTO create(@Valid LoginRequestDTO dto);



    SimplePageResponse<LoginResponseDTO> getAll(int page, int size);




    LoginResponseDTO getById(int id);

    void delete(int id);
}
 	