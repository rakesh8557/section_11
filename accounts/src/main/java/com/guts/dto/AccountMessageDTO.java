package com.guts.dto;

/**
 * @param accountNumber
 * @param name
 * @param email
 * @param mobileNumber
 */
public record AccountMessageDTO(Long accountNumber, String name, String email, String mobileNumber) {
}
