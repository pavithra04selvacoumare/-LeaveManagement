package com.organization.leavemanagement.model;
import java.time.LocalDate;

public class LeaveRecord {
    private String employeeId;
    private LeaveType leaveType;
    private int numberOfDays;
    private String reason;
    private LocalDate requestDate;
    private String status;

    public LeaveRecord(String employeeId, LeaveType leaveType, int numberOfDays,
                       String reason, LocalDate requestDate, String status) {
        this.employeeId = employeeId;
        this.leaveType = leaveType;
        this.numberOfDays = numberOfDays;
        this.reason = reason;
        this.requestDate = requestDate;
        this.status = status;
    }

    public String getEmployeeId() { return employeeId; }
    public LeaveType getLeaveType() { return leaveType; }
    public int getNumberOfDays() { return numberOfDays; }
    public String getReason() { return reason; }
    public LocalDate getRequestDate() { return requestDate; }
    public String getStatus() { return status; }

    @Override
    public String toString() {
        return "LeaveRecord{" +
                "employeeId='" + employeeId + '\'' +
                ", leaveType=" + leaveType +
                ", numberOfDays=" + numberOfDays +
                ", reason='" + reason + '\'' +
                ", requestDate=" + requestDate +
                ", status='" + status + '\'' +
                '}';
    }
}
