package com.peoplepro.DataModel;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import kals.com.core.model.Audit;
import lombok.Getter;
import lombok.Setter;

import java.time.ZonedDateTime;

@Getter
@Setter
public class Holiday extends Audit {

    private Long id;
    
    @NotBlank(message = "Title cannot be blank")
    private String title;
    
    @NotNull(message = "Date cannot be null")
    private ZonedDateTime date;
    
    private String description;
    
    @NotNull(message = "Holiday type cannot be null")
    private String holidayType;

}
