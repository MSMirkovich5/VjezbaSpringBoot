package hr.java.web.hardwareapp.service;

import hr.java.web.hardwareapp.domain.Hardware;
import hr.java.web.hardwareapp.dto.HardwareDTO;
import hr.java.web.hardwareapp.repository.HardwareRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class HardwareServiceImpl implements HardwareService{

    private final HardwareRepository hardwareRepository;

    public HardwareServiceImpl(HardwareRepository hardwareRepository) {
        this.hardwareRepository = hardwareRepository;
    }

    @Override
    public List<HardwareDTO> findAll() {
        return hardwareRepository.findAll().stream().map(HardwareDTO::new).collect(Collectors.toList());
    }

    @Override
    public HardwareDTO findByCode(String code) {
        return hardwareRepository.findByCode(code).map(HardwareDTO::new).orElse(null);
    }

    @Override
    public HardwareDTO create(HardwareDTO dto) {
        Hardware hardware = new Hardware(dto.getName(), null, "123456", 0, dto.getPrice());
        return new HardwareDTO(hardwareRepository.save(hardware));
    }

    @Override
    public HardwareDTO update(String code, HardwareDTO dto) {
        Hardware updated = new Hardware(dto.getName(), null, "123456", 0, dto.getPrice());
        return new HardwareDTO(hardwareRepository.update(code, updated));
    }

    @Override
    public void delete(String code) {
        hardwareRepository.delete(code);
    }

}
