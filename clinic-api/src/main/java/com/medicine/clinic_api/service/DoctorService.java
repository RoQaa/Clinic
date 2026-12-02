package com.medicine.clinic_api.service;

import com.medicine.clinic_api.dto.request.DoctorRequestDTO;
import com.medicine.clinic_api.dto.response.DoctorResponseDTO;
import com.medicine.clinic_api.entity.Doctor;
import com.medicine.clinic_api.entity.Specialty;
import com.medicine.clinic_api.exception.DoctorNotFoundException;
import com.medicine.clinic_api.exception.InvalidSortFieldException;
import com.medicine.clinic_api.exception.SpecialtyNotFoundException;
import com.medicine.clinic_api.repository.DoctorRepository;
import com.medicine.clinic_api.repository.SpecialtyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;

@Service
public class DoctorService {
    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of("id", "fullName", "email");
    private final DoctorRepository doctorRepository;
    private final SpecialtyRepository specialtyRepository;

    @Autowired
    public DoctorService(DoctorRepository doctorRepository, SpecialtyRepository specialtyRepository) {
        this.doctorRepository = doctorRepository;
        this.specialtyRepository = specialtyRepository;
    }

    private DoctorResponseDTO toResponse(Doctor d) {
        return new DoctorResponseDTO(d.getId(), d.getFullName(), d.getEmail(),
                d.getSpecialty().getName(), d.isActive());
    }

    public DoctorResponseDTO createDoctor(DoctorRequestDTO request) {
        Specialty specialty = specialtyRepository
                .findById(request.getSpecialtyId())
                .orElseThrow(() -> new SpecialtyNotFoundException("Specialty not found"));

        Doctor doctor = Doctor.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .salary(request.getSalary())
                .specialty(specialty)
                .build();

        return toResponse(doctorRepository.save(doctor));
    }

    public Page<DoctorResponseDTO> getAllDoctors(
            Integer page,
            Integer size,
            List<String> sortBy,
            List<String> directions
    ) {
        List<Sort.Order> orders = new ArrayList<>();

        for (String field : sortBy) {
            if (!ALLOWED_SORT_FIELDS.contains(field))
                throw new InvalidSortFieldException(field);
        }
        for (int i = 0; i < sortBy.size(); i++) {

            String field = sortBy.get(i);
            String direction = directions.get(i);

            Sort.Order order = direction.equalsIgnoreCase("desc")
                    ? Sort.Order.desc(field)
                    : Sort.Order.asc(field);

            orders.add(order);
        }

        Sort sort = Sort.by(orders);

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Doctor> doctors = doctorRepository.findAll(pageable);

        return doctors.map(this::toResponse);
    }

    public long getDoctorsCount() {
        return doctorRepository.count();
    }

    public List<DoctorResponseDTO> searchDoctorsByName(String name) {
        return doctorRepository.findByFullNameContaining(name)
                .stream()
                .map(this::toResponse).toList();
    }

    public List<DoctorResponseDTO> searchDoctorsBySalaryGreaterThan(BigDecimal salary) {
        return doctorRepository
                .findAllBySalaryGreaterThanAndActiveTrueOrderBySalaryDesc(salary)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<DoctorResponseDTO> getDoctorsBySpecialty(Integer specialtyId) {
        return doctorRepository
                .findAllBySpecialty_Id(specialtyId).stream()
                .map(this::toResponse).toList();
    }

    public DoctorResponseDTO getDoctorById(Integer id) {
        Doctor doc = doctorRepository.findById(id).orElseThrow(() -> new DoctorNotFoundException("Doctor not found"));
        return toResponse(doc);
    }

    public Map<String, Long> countDoctorsBySpecialty() {
        Map<String, Long> map = new HashMap<>();
        for (Doctor doctor : doctorRepository.findAll()) {
            map.merge(doctor.getSpecialty().getName(), 1L, Long::sum);
        }
        return map;
    }
}
