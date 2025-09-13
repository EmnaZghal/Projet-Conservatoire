package com.teacherService.teacher.dto;

import com.teacherService.teacher.entities.Specialty;

import java.util.Date;
import java.util.Set;
import java.util.UUID;

public class TeacherResponse {

    private UUID id;
    private String firstName;
    private String lastName;
    private String gender;
    private String address;
    private String phone;
    private String image;
    private String email;
    private Date hireDate;
    private String password;
    private Boolean available;


    public TeacherResponse() {
    }

    public TeacherResponse(UUID id, String firstName, String lastName, String gender, String address, String phone, String image, String email, String password, Date hireDate, Boolean available) {
        this.id = id;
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
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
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

    public Date getHireDate() {
        return hireDate;
    }

    public Boolean getAvailable() {
        return available;
    }

    public void setAvailable(Boolean available) {
        this.available = available;
    }

    public void setHireDate(Date hireDate) {
        this.hireDate = hireDate;
    }


}

