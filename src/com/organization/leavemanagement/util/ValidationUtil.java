package com.organization.leavemanagement.util;
import com.organization.leavemanagement.exception.InvalidLeaveRequestException;
import com.organization.leavemanagement.model.LeaveType;

public class ValidationUtil {
    // Validate that a string is not null or blank
    public static void validateString(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new InvalidLeaveRequestException(fieldName + " cannot be null or blank.");
        }
    }

    // Validate that a number is greater than zero
    public static void validatePositiveNumber(int value, String fieldName) {
        if (value <= 0) {
            throw new InvalidLeaveRequestException(fieldName + " must be greater than 0.");
        }
    }

    // Validate that the LeaveType enum value is valid
    public static void validateLeaveType(String leaveTypeStr) {
        try {
            LeaveType.valueOf(leaveTypeStr.toUpperCase());
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new InvalidLeaveRequestException(
                    "Invalid leave type: '" + leaveTypeStr + "'. Must be CASUAL, SICK, or EARNED.");
        }
    }

    // Validate max consecutive sick leaves (max 5)
    public static void validateSickLeaveLimit(LeaveType leaveType, int numberOfDays) {
        if (leaveType == LeaveType.SICK && numberOfDays > 5) {
            throw new InvalidLeaveRequestException(
                    "Maximum 5 consecutive sick leaves are allowed. Requested: " + numberOfDays);
        }
    }

    // Validate annual leave limit (max 20 days per year)
    public static void validateAnnualLeaveLimit(int totalUsed, int requested) {
        int annualLimit = 20;
        if (totalUsed + requested > annualLimit) {
            throw new InvalidLeaveRequestException(
                    "Annual leave limit of " + annualLimit + " days exceeded. " +
                            "Used: " + totalUsed + ", Requested: " + requested +
                            ", Remaining annual quota: " + (annualLimit - totalUsed));
        }
    }
}
