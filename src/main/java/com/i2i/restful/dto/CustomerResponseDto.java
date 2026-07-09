package com.i2i.restful.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Customer response payload")
public class CustomerResponseDto {

    @Schema(description = "Unique customer identifier", example = "1")
    private Long id;

    @Schema(description = "Customer first name", example = "Ali")
    private String firstName;

    @Schema(description = "Customer last name", example = "Kocer")
    private String lastName;

    @Schema(description = "Customer email address", example = "ali.kocer@example.com")
    private String email;

    @Schema(description = "Customer phone number", example = "+905551234567")
    private String phone;

    @Schema(description = "Record creation timestamp", example = "2026-04-21T10:30:00")
    private LocalDateTime createdAt;

    public CustomerResponseDto() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
