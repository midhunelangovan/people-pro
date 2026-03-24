package com.peoplepro.Controller;

import com.peoplepro.DataModel.Holiday;
import com.peoplepro.Service.HolidayService;
import com.peoplepro.UtilModel.PageResponse;
import com.peoplepro.authservice.Constants.HeaderUtilConstants;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/holidays")
public class HolidayController {

    private final HolidayService holidayService;

    public HolidayController(HolidayService holidayService) {
        this.holidayService = holidayService;
    }

    @PreAuthorize("hasAnyRole('ADMIN','HR','EMPLOYEE','TEAM_LEAD')")
    @GetMapping("")
    public ResponseEntity<PageResponse<Holiday>> getAllHolidays(
            @RequestHeader(name = HeaderUtilConstants.HEADER_AUTHORIZATION_TOKEN) String authToken,
            @RequestParam(name = "q", required = false) String query,
            Pageable pageable
    ) {
        return new ResponseEntity<>(holidayService.getAllHolidays(query, pageable), HttpStatus.OK);
    }

    @PreAuthorize("hasAnyRole('ADMIN','HR','EMPLOYEE','TEAM_LEAD')")
    @GetMapping("/{id}")
    public ResponseEntity<Holiday> getHoliday(
            @RequestHeader(name = HeaderUtilConstants.HEADER_AUTHORIZATION_TOKEN) String authToken,
            @PathVariable Long id
    ) {
        Holiday holiday = holidayService.getHolidayById(id);
        return new ResponseEntity<>(holiday, HttpStatus.OK);
    }

    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    @PostMapping("/create")
    public ResponseEntity<Holiday> createHoliday(
            @RequestHeader(name = HeaderUtilConstants.HEADER_AUTHORIZATION_TOKEN) String authToken,
            @RequestBody Holiday holiday
    ) {
        Holiday holidayResult = holidayService.createHoliday(holiday);
        return new ResponseEntity<>(holidayResult, HttpStatus.CREATED);
    }

    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    @PutMapping("/update/{id}")
    public ResponseEntity<Holiday> updateHoliday(
            @RequestHeader(name = HeaderUtilConstants.HEADER_AUTHORIZATION_TOKEN) String authToken,
            @RequestBody Holiday holiday,
            @PathVariable Long id
    ) {
        Holiday holidayResult = holidayService.updateHoliday(holiday, id);
        return new ResponseEntity<>(holidayResult, HttpStatus.OK);
    }

    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteHoliday(
            @RequestHeader(name = HeaderUtilConstants.HEADER_AUTHORIZATION_TOKEN) String authToken,
            @PathVariable Long id
    ) {
        holidayService.deleteHoliday(id);
        return new ResponseEntity<>(HttpHeaders.EMPTY, HttpStatus.NO_CONTENT);
    }

}
