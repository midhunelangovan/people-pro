package com.peoplepro.Enum;

import lombok.Getter;

@Getter
public enum HolidayType {

    PUBLIC_HOLIDAY("PublicHoliday"),
    RESTRICTED_HOLIDAY("RestrictedHoliday"),
    COMPANY_HOLIDAY("CompanyHoliday"),
    REGIONAL_HOLIDAY("RegionalHoliday"),
    SPECIAL_HOLIDAY("SpecialHoliday"),
    GAZETTED_HOLIDAY("GazettedHoliday"),
    FESTIVAL_HOLIDAY("FestivalHoliday");

    private final String holidayType;

    HolidayType(String holidayType) {
        this.holidayType = holidayType;
    }
}
