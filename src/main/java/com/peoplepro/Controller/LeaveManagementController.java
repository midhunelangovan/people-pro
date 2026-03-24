package com.peoplepro.Controller;

import com.peoplepro.DataModel.Leave;
import com.peoplepro.Service.LeaveService;
import com.peoplepro.UtilModel.PageResponse;
import com.peoplepro.authservice.Constants.HeaderUtilConstants;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/leave")
public class LeaveManagementController {

    private final LeaveService leaveService;

    public LeaveManagementController(LeaveService leaveService) {
        this.leaveService = leaveService;
    }

    @PreAuthorize("hasAnyRole('ADMIN','HR','TEAM_MEMBER','TEAM_LEAD')")
    @GetMapping("")
    public ResponseEntity<PageResponse<Leave>> getAllLeave(
            @RequestHeader(name = HeaderUtilConstants.HEADER_AUTHORIZATION_TOKEN) String authToken,
            @RequestParam(name = "q", required = false) String query,
            Pageable pageable
    ) {
        return new ResponseEntity<>(leaveService.getAll(query, pageable), HttpStatus.OK);
    }

    @PreAuthorize("hasAnyRole('ADMIN','HR','TEAM_MEMBER','TEAM_LEAD')")
    @GetMapping("/TEAM_MEMBER/{id}")
    public ResponseEntity<PageResponse<Leave>> getAllLeaveByTEAM_MEMBERId(
            @RequestHeader(name = HeaderUtilConstants.HEADER_AUTHORIZATION_TOKEN) String authToken,
            @PathVariable Long id,
            @RequestParam(name = "q", required = false) String query,
            Pageable pageable
    ) {
        return new ResponseEntity<>(leaveService.getAllLeaveByEmployeeId(id, query, pageable), HttpStatus.OK);
    }

    @PreAuthorize("hasAnyRole('ADMIN','HR','TEAM_MEMBER','TEAM_LEAD')")
    @PostMapping("/apply-leave")
    public ResponseEntity<Leave> applyLeave(
            @RequestHeader(name = HeaderUtilConstants.HEADER_AUTHORIZATION_TOKEN) String authToken,
            @RequestBody Leave leave
    ) {
        Leave leaveResult = leaveService.applyLeave(leave);
        return new ResponseEntity<>(leaveResult, HttpStatus.CREATED);
    }

    @PreAuthorize("hasAnyRole('ADMIN','HR','TEAM_LEAD')")
    @PatchMapping("/update-status/{teamLeadId}/{id}")
    public ResponseEntity<Leave> updateLeave(
            @RequestHeader(name = HeaderUtilConstants.HEADER_AUTHORIZATION_TOKEN) String authToken,
            @RequestBody Map<String, Object> updateLeavePayload,
            @PathVariable Long teamLeadId,
            @PathVariable(name = "id") Long leaveId
    ) {
        //TODO::in future teamLeadId should be fetched from spring context
        Leave LeaveResult = leaveService.updateLeave(teamLeadId, leaveId, updateLeavePayload);
        return new ResponseEntity<>(LeaveResult, HttpStatus.ACCEPTED);
    }

    @PreAuthorize("hasAnyRole('ADMIN','HR','TEAM_MEMBER','TEAM_LEAD')")
    @PutMapping("/cancel-leave/{id}")
    public ResponseEntity<Leave> cancelLeave(
            @RequestHeader(name = HeaderUtilConstants.HEADER_AUTHORIZATION_TOKEN) String authToken,
            @PathVariable(name = "id") Long leaveId
    ) {
        Leave leave = leaveService.cancelLeave(leaveId);
        return new ResponseEntity<>(leave, HttpStatus.OK);
    }

}
