package com.deutsche.deutsche.dto;

import lombok.*;

import java.time.LocalDate;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {

//    @Getter
//    @Setter
    private Long id;
//    @Setter
//    @Getter
    private String name;
//    @Getter
//    @Setter
    private LocalDate dateOfJoining;
    private boolean isActive;
// Use Lombok @Data instead
//    public EmployeeDTO(Long id, String name, LocalDate dateOfJoining, boolean isActive) {
//        this.id = id;
//        this.name = name;
//        this.dateOfJoining = dateOfJoining;
//        this.isActive = isActive;
//    }
//
//    public boolean isActive() {
//        return isActive;
//    }
//
//    public void setActive(boolean active) {
//        isActive = active;
 // }

}


