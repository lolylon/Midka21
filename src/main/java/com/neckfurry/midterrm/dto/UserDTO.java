package com.neckfurry.midterrm.dto;


import lombok.Data;

import java.time.LocalDate;

@Data
public class UserDTO {
    private Long id;
    private String name;
    private String email;
    private LocalDate birth;
    private Integer age;
}
