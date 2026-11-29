package com.medicine.clinic_api.dto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDate;

@AllArgsConstructor
@Getter
@Setter
public class DoctorRequestDTO {
    @NotBlank
    @Size(max = 150)
    private String fullName;

    @Email
    @Size(max = 150)
    private String email;

    @NotBlank
    @Size(max = 20)
    private String phone;

    @NotBlank
    @Size(max = 50)
    private String licenseNumber;

    @NotNull
    @Past
    private LocalDate birthDate;

    @NotBlank
    @Pattern(regexp = "[MF]")
    private String gender;

    @Size(max = 250)
    private String address;

    @NotNull
    private LocalDate hireDate;

    @PositiveOrZero
    private BigDecimal salary;

    @NotNull
    private Integer specialtyId;
}
