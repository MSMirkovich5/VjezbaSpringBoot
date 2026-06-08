package hr.java.web.hardwareapp.service;

import hr.java.web.hardwareapp.dto.HardwareDTO;
import jakarta.validation.Valid;

import java.util.List;

public interface HardwareService {

    List<HardwareDTO> findAll();

    HardwareDTO findByCode(String code);

    HardwareDTO create(@Valid HardwareDTO hardware);

    HardwareDTO update(String code, @Valid HardwareDTO hardware);

    void delete(String code);
}
