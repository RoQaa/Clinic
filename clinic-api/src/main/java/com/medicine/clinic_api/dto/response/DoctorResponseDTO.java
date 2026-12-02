package com.medicine.clinic_api.dto.response;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.Objects;

@Getter
@AllArgsConstructor
@ToString
//@EqualsAndHashCode
public class DoctorResponseDTO {
    private Integer id;
    private String fullName;
    private String email;
    private String specialtyName;
    private boolean active;

    @Override
    public boolean equals(Object o) {
        if (o == this)
            return true;
        if (!(o instanceof DoctorResponseDTO other))
            return false;
        return Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
