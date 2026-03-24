package com.peoplepro.DataModel;

import lombok.Getter;
import lombok.Setter;

import java.time.ZonedDateTime;

@Getter
@Setter
public class Holiday {

    private Long id;
    private String title;
    private ZonedDateTime date;
    private String description;
    private String holidayType;

}
