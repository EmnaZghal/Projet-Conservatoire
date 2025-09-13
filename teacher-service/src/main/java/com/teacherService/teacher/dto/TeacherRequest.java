package com.teacherService.teacher.dto;

import com.teacherService.teacher.entities.Specialty;
import jakarta.validation.constraints.*;

import java.util.Date;
import java.util.Set;

public class TeacherRequest {

    @NotBlank(message = "First name is required")
    @Pattern(regexp = "^[a-zA-ZÀ-ÿ]+$", message = "First name should not contain numbers")
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Pattern(regexp = "^[a-zA-ZÀ-ÿ]+$", message = "First name should not contain numbers")
    private String lastName;

    @NotBlank(message = "Gender is required")
    @Pattern(regexp = "^(F|M)$", message = "Gender must be 'F' or 'M'")
    private String gender;

    @NotBlank(message = "Address is required")
    private String address;

    @Pattern(regexp = "\\d{8}", message = "Phone number must contain exactly 8 digits")
    private String phone;

    private String image;

    @NotBlank(message = "Email is required")
    @Email(message = "Email address must be valid")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must be at least 8 characters long")
    private String password;

    @NotNull(message = "Hire date is required")
    private Date hireDate;

    @NotBlank(message = "Available is requires")
    private Boolean available;


    public TeacherRequest() {
    }

    public TeacherRequest(String firstName, String lastName, String gender, String address, String phone, String image, String email, String password, Date hireDate,Boolean available) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.address = address;
        this.phone = phone;
        this.image = image;
        this.email = email;
        this.password = password;
        this.hireDate = hireDate;
        this.available = available;

    }

    // Getters and Setters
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

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Date getHireDate() {
        return hireDate;
    }

    public void setHireDate(Date hireDate) {
        this.hireDate = hireDate;
    }

    public Boolean getAvailable() {
        return available;
    }

    public void setAvailable(Boolean available) {
        this.available = available;
    }


}
