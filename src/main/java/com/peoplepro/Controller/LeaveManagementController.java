package com.peoplepro.Controller;

import com.peoplepro.DataModel.Leave;
import com.peoplepro.Service.LeaveService;
import kals.com.core.model.PageResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/leave")
public class LeaveManagementController {

    private final LeaveService leaveService;

    public LeaveManagementController(LeaveService leaveService) {
        this.leaveService = leaveService;
    }

    @GetMapping("/TEAM_MEMBER/{id}")
    public ResponseEntity<PageResponse<Leave>> getAllLeaveByTEAM_MEMBERId(
            @PathVariable Long id,
            @RequestParam(name = "q", required = false) String query,
            Pageable pageable
    ) {
        return new ResponseEntity<>(leaveService.getAllLeaveByEmployeeId(id, query, pageable), HttpStatus.OK);
    }

    @PostMapping("/apply-leave")
    public ResponseEntity<Leave> applyLeave(
            @Valid @RequestBody Leave leave
    ) {
        log.info("Received request to apply leave for employee ID: {}", leave.getEmployeeId());
        Leave leaveResult = leaveService.applyLeave(leave);
        return new ResponseEntity<>(leaveResult, HttpStatus.CREATED);
    }

    @PatchMapping("/update-status/{id}")
    public ResponseEntity<Leave> updateLeave(
            @RequestBody Map<String, Object> updateLeavePayload,
            @PathVariable(name = "id") Long leaveId
    ) {
        log.info("Received request to update status for leave ID: {}", leaveId);
        Leave leaveResult = leaveService.updateLeave(leaveId, updateLeavePayload);
        return new ResponseEntity<>(leaveResult, HttpStatus.ACCEPTED);
    }

    @PutMapping("/cancel-leave/{id}")
    public ResponseEntity<Leave> cancelLeave(
            @PathVariable(name = "id") Long leaveId
    ) {
        log.info("Received request to cancel leave ID: {}", leaveId);
        Leave leave = leaveService.cancelLeave(leaveId);
        return new ResponseEntity<>(leave, HttpStatus.OK);
    }

}
