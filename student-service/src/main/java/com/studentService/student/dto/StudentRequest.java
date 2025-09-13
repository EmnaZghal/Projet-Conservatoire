package com.studentService.student.dto;

import jakarta.validation.constraints.*;



public class StudentRequest {

    @NotBlank(message = "First name is required")
    private String firstName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    @Min(value = 3, message = "Age must be greater than or equal to 3")
    @Max(value = 100, message = "Age must be less than or equal to 100")
    private int age;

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

    public StudentRequest() {
    }

    public StudentRequest(String firstName, String lastName, int age, String gender, String address, String phone, String  image, String email, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.gender = gender;
        this.address = address;
        this.phone = phone;
        this.image = image;
        this.email = email;
        this.password = password;
    }

    // Getters et setters
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getAddress() {
        return address;
    }

    public String getPhone() {
        return phone;
    }

    public String  getImage() {
        return image;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setImage(String  image) { // Modifier pour accepter MultipartFile
        this.image = image;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
