package com.peoplepro.Service;

import com.peoplepro.DataModel.Employee;
import com.peoplepro.DataModel.Leave;
import com.peoplepro.Entity.LeaveEntity;
import com.peoplepro.Enum.LeaveStatus;
import com.peoplepro.ExceptionHandler.Exceptions.AccessDeniedException;
import com.peoplepro.ExceptionHandler.Exceptions.DataIntegrityViolationException;
import com.peoplepro.ExceptionHandler.Exceptions.DataValidationException;
import com.peoplepro.ExceptionHandler.Exceptions.ResourceNotFoundException;
import com.peoplepro.Mapper.LeaveMapper;
import com.peoplepro.Repository.LeaveRepository;
import com.peoplepro.UtilModel.PageResponse;
import com.peoplepro.Utils.CommonSpecification;
import com.peoplepro.Utils.PageUtil;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

@Service
public class LeaveService {

    private final LeaveRepository leaveRepository;
    private final LeaveMapper leaveMapper;
    private final EmployeeService employeeService;
    private final HolidayService holidayService;

    public LeaveService(LeaveRepository leaveRepository, LeaveMapper leaveMapper, EmployeeService employeeService, HolidayService holidayService) {
        this.leaveRepository = leaveRepository;
        this.leaveMapper = leaveMapper;
        this.employeeService = employeeService;
        this.holidayService = holidayService;
    }

    public PageResponse<Leave> getAll(String query, Pageable pageable) {
        pageable = pageable.withPage(PageUtil.calculatePageNumber(pageable));
        CommonSpecification<LeaveEntity> specification = new CommonSpecification<>(query);

        Page<LeaveEntity> leaveEntityPage = leaveRepository.findAll(specification, pageable);
        List<Leave> leaveList = leaveMapper.toDtoList(leaveEntityPage.getContent());

        PageResponse<Leave> leavePageResponse = new PageResponse<>();
        leavePageResponse.setPage(PageUtil.buildPageResponse(leaveEntityPage));
        leavePageResponse.setContent(leaveList);

        return leavePageResponse;
    }

    public PageResponse<Leave> getAllLeaveByEmployeeId(Long employeeId, String query, Pageable pageable) {
        pageable = pageable.withPage(PageUtil.calculatePageNumber(pageable));
        CommonSpecification<LeaveEntity> specification = new CommonSpecification<>(query);
        Page<LeaveEntity> leaveEntityPage = leaveRepository.findAllByEmployeeId(employeeId, specification, pageable);
        List<Leave> leaveList = leaveMapper.toDtoList(leaveEntityPage.getContent());
        PageResponse<Leave> leavePageResponse = new PageResponse<>();
        leavePageResponse.setPage(PageUtil.buildPageResponse(leaveEntityPage));
        leavePageResponse.setContent(leaveList);
        return leavePageResponse;
    }

    public Leave applyLeave(Leave leave) {
        //Business Level validation for leave
        validLeave(leave);
        LeaveEntity leaveEntity = leaveMapper.toEntity(leave);
        Duration duration = Duration.between(leave.getFromDate(), leave.getToDate());
        leaveEntity.setStatus(LeaveStatus.PENDING);
        leaveEntity.setNoOfDays(duration.toDays() == 0 ? 1 : duration.toDays() + 1);
        return leaveMapper.toDto(leaveRepository.save(leaveEntity));
    }

    private void validLeave(Leave leave) {
        if (holidayService.getHolidayByDate(leave.getFromDate()) != null) {
            throw new DataValidationException("LEAVE_005");
        }
        if (leave.getFromDate().isAfter(leave.getToDate())) {
            throw new DataValidationException("LEAVE_004");
        }
    }

    public Leave cancelLeave(Long id) {
        Optional<LeaveEntity> leaveEntityOptional = leaveRepository.findById(id);
        if (leaveEntityOptional.isPresent()) {
            LeaveEntity leaveEntity = leaveEntityOptional.get();
            validLeaveStatus(leaveEntity);
            leaveEntity.setStatus(LeaveStatus.CANCELLED);
            return leaveMapper.toDto(leaveRepository.save(leaveEntity));
        }
        return null;
    }


    public Leave updateLeave(Long teamLeadId, Long leaveId, Map<String, Object> updateLeavePayload) {
        Employee employee = employeeService.getEmployeeById(teamLeadId);
        isValidTeamLead(employee);
        Optional<LeaveEntity> leaveEntityOptional = leaveRepository.findById(leaveId);
        String status = (String) updateLeavePayload.get("status");
        String comments = (String) updateLeavePayload.get("comments");
        if (status == null && comments == null) {
            return null;
        }
        //Leave details not found
        if (leaveEntityOptional.isEmpty()) {
            throw new ResourceNotFoundException("LEAVE_001");
        }
        LeaveEntity leaveEntity = leaveEntityOptional.get();
        if (Objects.equals(employee.getId(), leaveEntity.getEmployeeId())) {
            throw new AccessDeniedException("AUTH_401");
        }
        updateLeaveStatus(status, employee, leaveEntity);
        updateLeaveComments(leaveEntity, comments);
        return leaveMapper.toDto(leaveRepository.save(leaveEntity));
    }

    private void updateLeaveComments(LeaveEntity leaveEntity, String comments) {
        if (comments != null) {
            leaveEntity.setComments(comments);
        }
    }

    private void updateLeaveStatus(String status, Employee employeeDetails, LeaveEntity leaveEntity) {
        if (status != null) {
            validLeaveStatus(leaveEntity);
            try {
                LeaveStatus leaveStatus = LeaveStatus.valueOf(status);
                if (leaveStatus == LeaveStatus.APPROVED) {
                    approveLeave(leaveEntity);
                } else if (leaveStatus == LeaveStatus.REJECTED) {
                    rejectLeave(leaveEntity);
                }
            } catch (Exception e) {
                //Invalid leave status
                throw new DataValidationException("LEAVE_002");
            }
            leaveEntity.setModifiedBy(employeeDetails.getFirstName() + employeeDetails.getLastName());
            leaveEntity.setModifiedOn(ZonedDateTime.now());
        }
    }

    private void validLeaveStatus(LeaveEntity leaveEntity) {
        if (leaveEntity.getStatus().equals(LeaveStatus.APPROVED)
                || leaveEntity.getStatus().equals(LeaveStatus.REJECTED)) {
            throw new DataIntegrityViolationException(("LEAVE_003"));
        }
    }

    private void isValidTeamLead(Employee employee) {
        if (employee == null) {
            throw new ResourceNotFoundException("EMP_002");
        }
        if (!employee.getIsTeamLead()) {
            throw new AccessDeniedException("AUTH_401");
        }
    }

    private void rejectLeave(LeaveEntity leaveEntity) {
        leaveEntity.setStatus(LeaveStatus.REJECTED);
    }

    private void approveLeave(LeaveEntity leaveEntity) {
        leaveEntity.setStatus(LeaveStatus.APPROVED);
    }

}
